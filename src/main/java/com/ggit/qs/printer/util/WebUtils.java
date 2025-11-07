package com.ggit.qs.printer.util;

import com.ggit.qs.printer.DQ;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.StringWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Map;

import static java.util.Objects.isNull;
import static java.util.Objects.nonNull;

/**
 * @author qingluo
 * @since 2025/4/2
 */
public class WebUtils {
    private static final Logger logger = LoggerFactory.getLogger(WebUtils.class);

    private WebUtils() {
        throw new UnsupportedOperationException("WebUtils");
    }

    private static SSLContext ctx = null;

    private static HostnameVerifier verifier = null;

    private static SSLSocketFactory socketFactory = null;

    private static final String DEFAULT_CHARSET = DQ.DEFAULT_CHARSET;


    private static class DefaultTrustManager implements X509TrustManager {
        public X509Certificate[] getAcceptedIssuers() {
            return null;
        }

        public void checkClientTrusted(X509Certificate[] chain,
                                       String authType) throws CertificateException {
        }

        public void checkServerTrusted(X509Certificate[] chain,
                                       String authType) throws CertificateException {
        }
    }

    static {

        try {
            ctx = SSLContext.getInstance("TLS");
            ctx.init(new KeyManager[0], new TrustManager[]{new DefaultTrustManager()},
                    new SecureRandom());

            ctx.getClientSessionContext().setSessionTimeout(15);
            ctx.getClientSessionContext().setSessionCacheSize(1000);

            socketFactory = ctx.getSocketFactory();
        } catch (Exception ignored) {
        }

        verifier = (hostname, session) -> true;

    }

    public static String buildQuery(DQMap paramsMap, String charset) throws IOException {
        if (isNull(paramsMap) || paramsMap.isEmpty()) {
            return null;
        }
        final StringBuilder querySb = new StringBuilder();
        for (Map.Entry<String, String> entry : paramsMap.entrySet()) {
            querySb.append("&").append(entry.getKey()).append("=").append(URLEncoder.encode(entry.getValue(), charset));
        }
        return querySb.substring(1);
    }

    public static String post(String url, String bizContent, Map<String, String> headers, String charset, int connectTimeoutMS, int readTimeoutMS) throws IOException {
        final String contentType = DQ.CONTENT_TYPE_VALUE;
        String resp = null;
        try {
            resp = doPost(new URL(url), headers, contentType, bizContent.getBytes(charset), connectTimeoutMS, readTimeoutMS);
        } finally {
            logger.info("url={},request={}, response={}", url, bizContent, resp);
        }
        return resp;
    }

    public static String get(String url, DQMap dqMap, Map<String, String> headers, int connectTimeoutMS, int readTimeoutMS) throws IOException {
        String queryParams = buildQuery(dqMap, DEFAULT_CHARSET);
        if (nonNull(queryParams) && !queryParams.isEmpty()) {
            if (url.contains("?")) {
                url = url + "&" + queryParams;
            } else {
                url = url + "?" + queryParams;
            }
        }
        String resp = null;
        try {
            resp = doGet(new URL(url), headers, connectTimeoutMS, readTimeoutMS);
        } finally {
            logger.info("url={},request={}, response={}", url, queryParams, resp);
        }
        return resp;
    }

    private static String doGet(URL url, Map<String, String> headers, int connectTimeout, int readTimeout) throws IOException {
        final HttpURLConnection httpConn = getConnection(url, "GET", null);
        httpConn.setReadTimeout(readTimeout);
        httpConn.setConnectTimeout(connectTimeout);

        // 设置请求头
        if (nonNull(headers) && !headers.isEmpty()) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                httpConn.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }

        String resp;
        try {
            resp = getResponseAsString(httpConn);
        } finally {
            if (nonNull(httpConn)) {
                httpConn.disconnect();
            }
        }
        return resp;
    }

    public static String doPost(URL url, Map<String, String> headers, String contentType, byte[] realContent,
                                int connectTimeout, int readTimeout) throws IOException {
        final HttpURLConnection httpConn = getConnection(url, "POST", contentType);
        httpConn.setReadTimeout(readTimeout);
        httpConn.setConnectTimeout(connectTimeout);
        // 设置请求头
        if (nonNull(headers) && !headers.isEmpty()) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                httpConn.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        OutputStream out = null;
        String resp;
        try {
            out = httpConn.getOutputStream();
            out.write(realContent);
            resp = getResponseAsString(httpConn);
        } finally {
            if (nonNull(out)) {
                out.close();
            }
            if (nonNull(httpConn)) {
                httpConn.disconnect();
            }
        }
        return resp;
    }

    private static String getResponseAsString(HttpURLConnection conn) throws IOException {
        String charset = getResponseCharset(conn.getContentType());
        InputStream es = conn.getErrorStream();
        if (es == null) {
            return getStreamAsString(conn.getInputStream(), charset);
        } else {
            String msg = getStreamAsString(es, charset);
            if (StringUtils.isEmpty(msg)) {
                throw new IOException(conn.getResponseCode() + ":" + conn.getResponseMessage());
            } else {
                throw new IOException(msg);
            }
        }
    }

    private static String getResponseCharset(String contentType) {
        String charset = DEFAULT_CHARSET;
        if (!StringUtils.isEmpty(contentType)) {
            String[] params = contentType.split(";");
            for (String param : params) {
                param = param.trim();
                if (param.startsWith("charset")) {
                    String[] pair = param.split("=", 2);
                    if (pair.length == 2) {
                        if (!StringUtils.isEmpty(pair[1])) {
                            charset = pair[1].trim();
                        }
                    }
                    break;
                }
            }
        }
        return charset;
    }

    private static String getStreamAsString(InputStream stream, String charset) throws IOException {
        try {
            BufferedReader reader = new BufferedReader(new InputStreamReader(stream, charset));
            StringWriter writer = new StringWriter();

            char[] chars = new char[256];
            int count = 0;
            while ((count = reader.read(chars)) > 0) {
                writer.write(chars, 0, count);
            }

            return writer.toString();
        } finally {
            if (stream != null) {
                stream.close();
            }
        }
    }


    private static HttpURLConnection getConnection(URL url, String method, String contentType)
            throws IOException {
        HttpURLConnection conn = null;
        if ("https".equals(url.getProtocol())) {
            HttpsURLConnection httpsConn = (HttpsURLConnection) url.openConnection();
            httpsConn.setHostnameVerifier(verifier);
            httpsConn.setSSLSocketFactory(socketFactory);
            conn = httpsConn;
        } else {
            conn = (HttpURLConnection) url.openConnection();
        }
        conn.setRequestMethod(method);
        conn.setDoOutput(true);
        conn.setDoInput(true);
        conn.setRequestProperty("Accept", "*/*");
        conn.setRequestProperty("User-Agent", "ggit-openapi-sdk-java");
        conn.setRequestProperty(DQ.CONTENT_TYPE, contentType);
        return conn;
    }
}
