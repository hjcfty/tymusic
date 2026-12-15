package com.github.catvod.net;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
/** 独立版替代壳子 catvod 的 OkHttp 入口：同签名，标准 OkHttp 客户端。 */
public class OkHttp {
    private static final OkHttpClient CLIENT = new OkHttpClient.Builder()
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .followRedirects(true)
            .followSslRedirects(true)
            .build();
    public static OkHttpClient client() { return CLIENT; }
    public static Call newCall(String url, Map<String, String> headers) {
        return CLIENT.newCall(request(url, headers).build());
    }
    public static Call newCall(String url, Map<String, String> headers, RequestBody body) {
        return CLIENT.newCall(request(url, headers).post(body).build());
    }
    private static Request.Builder request(String url, Map<String, String> headers) {
        Request.Builder b = new Request.Builder().url(url);
        if (headers != null) for (Map.Entry<String, String> e : headers.entrySet())
            if (e.getKey() != null && e.getValue() != null) b.header(e.getKey(), e.getValue());
        return b;
    }
}
