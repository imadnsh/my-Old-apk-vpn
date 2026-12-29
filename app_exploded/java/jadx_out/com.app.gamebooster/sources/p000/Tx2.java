package p000;

import com.speedchecker.android.sdk.Models.Config.Config;
import com.speedchecker.android.sdk.Models.Netflix.NetflixServers;
import com.speedchecker.android.sdk.Public.Model.ServerInfo;
import com.speedchecker.android.sdk.Public.Model.UserObjectWrapper;
import com.speedchecker.android.sdk.Public.Server;
import java.util.List;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Url;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public interface Tx2 {
    @GET
    /* renamed from: a */
    Call<Config> m7194a(@Url String str);

    @POST
    /* renamed from: a */
    Call<List<Server>> m7195a(@Url String str, @Body UserObjectWrapper userObjectWrapper);

    @FormUrlEncoded
    @POST
    /* renamed from: a */
    Call<String> m7196a(@Url String str, @Field("chat_id") String str2, @Field("text") String str3);

    @GET
    /* renamed from: b */
    Call<List<ServerInfo>> m7197b(@Url String str);

    @POST
    /* renamed from: b */
    Call<Void> m7198b(@Url String str, @Body RequestBody requestBody, @Header("Authorization") String str2);

    @GET
    /* renamed from: c */
    Call<String> m7199c(@Url String str);

    @POST
    @Multipart
    /* renamed from: c */
    Call<String> m7200c(@Url String str, @Part MultipartBody.Part part);

    @GET
    /* renamed from: d */
    Call<NetflixServers> m7201d(@Url String str);

    @POST
    /* renamed from: d */
    Call<Void> m7202d(@Url String str, @Body RequestBody requestBody);

    @GET
    /* renamed from: e */
    Call<String> m7203e(@Url String str);
}
