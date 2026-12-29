.class public final LHr;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final synthetic a:Lokhttp3/Response;

.field public final synthetic b:LIr;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/io/File;

.field public final synthetic e:LFr;

.field public final synthetic f:LHS;


# direct methods
.method public constructor <init>(Lokhttp3/Response;LIr;Ljava/lang/String;Ljava/io/File;LFr;LHS;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LHr;->a:Lokhttp3/Response;

    iput-object p2, p0, LHr;->b:LIr;

    iput-object p3, p0, LHr;->c:Ljava/lang/String;

    iput-object p4, p0, LHr;->d:Ljava/io/File;

    iput-object p5, p0, LHr;->e:LFr;

    iput-object p6, p0, LHr;->f:LHS;

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/Map;Lokio/Buffer;Z)V
    .locals 11

    const-string v0, "total"

    const-string v1, "done"

    const-string v2, "status"

    iget-object v10, p0, LHr;->f:LHS;

    if-eqz p3, :cond_1

    iget-object p3, p0, LHr;->a:Lokhttp3/Response;

    invoke-virtual {p3}, Lokhttp3/Response;->-deprecated_code()I

    move-result p3

    const-string v0, "X-Http-Status"

    invoke-interface {p1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const-string p3, "0"

    invoke-interface {p1, v0, p3}, Ljava/util/Map;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/String;

    invoke-static {p3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p3

    :cond_0
    move v5, p3

    sget-object p3, Lokhttp3/Headers;->Companion:Lokhttp3/Headers$Companion;

    invoke-virtual {p3, p1}, Lokhttp3/Headers$Companion;->-deprecated_of(Ljava/util/Map;)Lokhttp3/Headers;

    move-result-object v6

    iget-object v8, p0, LHr;->d:Ljava/io/File;

    iget-object v9, p0, LHr;->e:LFr;

    iget-object v3, p0, LHr;->b:LIr;

    iget-object v4, p0, LHr;->c:Ljava/lang/String;

    move-object v7, p2

    invoke-static/range {v3 .. v10}, LIr;->a(LIr;Ljava/lang/String;ILokhttp3/Headers;Lokio/BufferedSource;Ljava/io/File;LFr;LHS;)V

    return-void

    :cond_1
    move-object v7, p2

    const-string p2, "Content-Type"

    invoke-interface {p1, p2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_6

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    const-string p2, "application/json"

    invoke-static {p1, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    goto :goto_3

    :cond_2
    :try_start_0
    new-instance p1, Lorg/json/JSONObject;

    invoke-virtual {v7}, Lokio/Buffer;->readUtf8()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_3

    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    goto :goto_0

    :catch_0
    move-exception v0

    move-object p1, v0

    goto :goto_2

    :cond_3
    const-string p2, "Bundling"

    :goto_0
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result p3

    const/4 v2, 0x0

    if-eqz p3, :cond_4

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result p3

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    goto :goto_1

    :cond_4
    move-object p3, v2

    :goto_1
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    :cond_5
    invoke-virtual {v10, p2, p3, v2}, LHS;->M(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :goto_2
    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Error parsing progress JSON. "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "ReactNative"

    invoke-static {p2, p1}, Lv50;->h(Ljava/lang/String;Ljava/lang/String;)V

    :cond_6
    :goto_3
    return-void
.end method
