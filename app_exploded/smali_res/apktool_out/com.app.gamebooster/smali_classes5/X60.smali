.class public final LX60;
.super LSa1;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LZ60;


# direct methods
.method public synthetic constructor <init>(LZ60;I)V
    .locals 0

    iput p2, p0, LX60;->a:I

    iput-object p1, p0, LX60;->b:LZ60;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(LHw0;Ljava/lang/Object;)V
    .locals 5

    iget v0, p0, LX60;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LX60;->b:LZ60;

    iget-object v1, v0, LZ60;->c:Ljava/util/LinkedHashMap;

    monitor-enter v1

    :try_start_0
    check-cast p2, Lorg/json/JSONObject;

    if-eqz p2, :cond_3

    const-string v2, "file"

    invoke-virtual {p2, v2}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    move-result v2

    if-eqz v2, :cond_2

    const-string v3, "size"

    invoke-virtual {p2, v3}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    move-result p2

    if-eqz p2, :cond_1

    iget-object v0, v0, LZ60;->c:Ljava/util/LinkedHashMap;

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LY60;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p2}, LY60;->a(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, LHw0;->O(Ljava/lang/Object;)V

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :catch_0
    move-exception p2

    goto :goto_0

    :cond_0
    new-instance p2, Ljava/lang/Exception;

    const-string v0, "invalid file handle, it might have timed out"

    invoke-direct {p2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_1
    new-instance p2, Ljava/lang/Exception;

    const-string v0, "invalid or missing read size"

    invoke-direct {p2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_2
    new-instance p2, Ljava/lang/Exception;

    const-string v0, "invalid or missing file handle"

    invoke-direct {p2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_3
    new-instance p2, Ljava/lang/Exception;

    const-string v0, "params must be an object { file: handle, size: number }"

    invoke-direct {p2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    :try_start_1
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, LHw0;->y(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_1
    monitor-exit v1

    return-void

    :goto_2
    monitor-exit v1

    throw p1

    :pswitch_0
    iget-object v0, p0, LX60;->b:LZ60;

    iget-object v1, v0, LZ60;->c:Ljava/util/LinkedHashMap;

    monitor-enter v1

    :try_start_2
    instance-of v2, p2, Ljava/lang/Number;

    if-eqz v2, :cond_5

    iget-object v2, v0, LZ60;->c:Ljava/util/LinkedHashMap;

    invoke-virtual {v2, p2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LY60;

    if-eqz v2, :cond_4

    iget-object v0, v0, LZ60;->c:Ljava/util/LinkedHashMap;

    invoke-static {v0}, LCg2;->m(Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, p2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p2, v2, LY60;->a:Ljava/io/FileInputStream;

    invoke-virtual {p2}, Ljava/io/FileInputStream;->close()V

    const-string p2, ""

    invoke-virtual {p1, p2}, LHw0;->O(Ljava/lang/Object;)V

    goto :goto_4

    :catchall_1
    move-exception p1

    goto :goto_5

    :catch_1
    move-exception p2

    goto :goto_3

    :cond_4
    new-instance p2, Ljava/lang/Exception;

    const-string v0, "invalid file handle, it might have timed out"

    invoke-direct {p2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_5
    new-instance p2, Ljava/lang/Exception;

    const-string v0, "params must be a file handle"

    invoke-direct {p2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p2
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :goto_3
    :try_start_3
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, LHw0;->y(Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :goto_4
    monitor-exit v1

    return-void

    :goto_5
    monitor-exit v1

    throw p1

    :pswitch_1
    const-string v0, "unsupported mode: "

    iget-object v1, p0, LX60;->b:LZ60;

    iget-object v2, v1, LZ60;->c:Ljava/util/LinkedHashMap;

    monitor-enter v2

    :try_start_4
    check-cast p2, Lorg/json/JSONObject;

    if-eqz p2, :cond_9

    const-string v3, "mode"

    invoke-virtual {p2, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_8

    const-string v4, "filename"

    invoke-virtual {p2, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_7

    const-string v4, "r"

    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-static {v1, p2}, LZ60;->a(LZ60;Ljava/lang/String;)I

    move-result p2

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-virtual {p1, p2}, LHw0;->O(Ljava/lang/Object;)V

    goto :goto_7

    :catchall_2
    move-exception p1

    goto :goto_8

    :catch_2
    move-exception p2

    goto :goto_6

    :cond_6
    invoke-virtual {v0, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {v0, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_7
    new-instance p2, Ljava/lang/Exception;

    const-string v0, "missing params.filename"

    invoke-direct {p2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_8
    new-instance p2, Ljava/lang/Exception;

    const-string v0, "missing params.mode"

    invoke-direct {p2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_9
    new-instance p2, Ljava/lang/Exception;

    const-string v0, "params must be an object { mode: string, filename: string }"

    invoke-direct {p2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p2
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :goto_6
    :try_start_5
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, LHw0;->y(Ljava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    :goto_7
    monitor-exit v2

    return-void

    :goto_8
    monitor-exit v2

    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
