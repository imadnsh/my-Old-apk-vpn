.class public final LuS;
.super Landroid/os/AsyncTask;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LxS;


# direct methods
.method public synthetic constructor <init>(LxS;I)V
    .locals 0

    iput p2, p0, LuS;->a:I

    iput-object p1, p0, LuS;->b:LxS;

    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    return-void
.end method


# virtual methods
.method public final doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    iget v0, p0, LuS;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, [Ljava/lang/Void;

    const-string v0, "params"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LuS;->b:LxS;

    iget-object v0, p1, LxS;->b:Landroid/content/Context;

    iget-object v1, p1, LxS;->g:Ljava/lang/String;

    invoke-static {v0}, LV81;->l(Landroid/content/Context;)Ljava/util/Map;

    move-result-object v0

    const-string v2, "deviceName"

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_0

    const-string p1, "ReactNative"

    const-string v0, "Could not get device name from Inspector Host Metadata."

    invoke-static {p1, v0}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    new-instance v2, Lcom/facebook/react/devsupport/CxxInspectorPackagerConnection;

    sget-object v3, Ljava/util/Locale;->US:Ljava/util/Locale;

    iget-object v4, p1, LxS;->c:LTs;

    invoke-virtual {v4}, LTs;->Y()Ljava/lang/String;

    move-result-object v4

    invoke-static {}, LV81;->k()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v1}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p1}, LxS;->b()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-static {}, Lcom/facebook/react/devsupport/InspectorFlags;->getIsProfilingBuild()Z

    move-result v8

    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v8

    filled-new-array {v4, v5, v6, v7, v8}, [Ljava/lang/Object;

    move-result-object v4

    const/4 v5, 0x5

    invoke-static {v4, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v4

    const-string v5, "http://%s/inspector/device?name=%s&app=%s&device=%s&profiling=%b"

    invoke-static {v3, v5, v4}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3, v0, v1}, Lcom/facebook/react/devsupport/CxxInspectorPackagerConnection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v2}, Lcom/facebook/react/devsupport/CxxInspectorPackagerConnection;->connect()V

    iput-object v2, p1, LxS;->i:Lcom/facebook/react/devsupport/CxxInspectorPackagerConnection;

    :goto_0
    const/4 p1, 0x0

    return-object p1

    :pswitch_0
    check-cast p1, [Ljava/lang/Void;

    const-string v0, "params"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LuS;->b:LxS;

    iget-object v0, p1, LxS;->h:LQz0;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    iget-object v0, v0, LQz0;->b:Ljava/lang/Object;

    check-cast v0, LWD1;

    const/4 v2, 0x1

    iput-boolean v2, v0, LWD1;->e:Z

    :try_start_0
    iget-object v2, v0, LWD1;->g:Lokhttp3/WebSocket;

    if-eqz v2, :cond_1

    const-string v3, "End of session"

    const/16 v4, 0x3e8

    invoke-interface {v2, v4, v3}, Lokhttp3/WebSocket;->close(ILjava/lang/String;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_1
    iput-object v1, v0, LWD1;->g:Lokhttp3/WebSocket;

    iput-object v1, v0, LWD1;->b:LQz0;

    :cond_2
    iput-object v1, p1, LxS;->h:LQz0;

    return-object v1

    :pswitch_1
    check-cast p1, [Ljava/lang/Void;

    const-string v0, "params"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LuS;->b:LxS;

    iget-object v0, p1, LxS;->i:Lcom/facebook/react/devsupport/CxxInspectorPackagerConnection;

    if-eqz v0, :cond_3

    invoke-interface {v0}, LNm0;->closeQuietly()V

    :cond_3
    const/4 v0, 0x0

    iput-object v0, p1, LxS;->i:Lcom/facebook/react/devsupport/CxxInspectorPackagerConnection;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
