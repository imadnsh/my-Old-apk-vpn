.class public final LwS;
.super Landroid/os/AsyncTask;
.source "SourceFile"


# instance fields
.field public final synthetic a:Lty2;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:LxS;


# direct methods
.method public constructor <init>(Lty2;Ljava/lang/String;LxS;)V
    .locals 0

    iput-object p1, p0, LwS;->a:Lty2;

    iput-object p2, p0, LwS;->b:Ljava/lang/String;

    iput-object p3, p0, LwS;->c:LxS;

    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    return-void
.end method


# virtual methods
.method public final doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    check-cast p1, [Ljava/lang/Void;

    const-string v0, "backgroundParams"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v0, LvS;

    const/4 v1, 0x0

    iget-object v2, p0, LwS;->a:Lty2;

    invoke-direct {v0, v2, v1}, LvS;-><init>(Lty2;I)V

    const-string v1, "reload"

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, LvS;

    const/4 v1, 0x1

    invoke-direct {v0, v2, v1}, LvS;-><init>(Lty2;I)V

    const-string v1, "devMenu"

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, LZ60;

    invoke-direct {v0}, LZ60;-><init>()V

    iget-object v0, v0, LZ60;->d:Ljava/util/LinkedHashMap;

    invoke-interface {p1, v0}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    new-instance v0, LX81;

    invoke-direct {v0, v2}, LX81;-><init>(Lty2;)V

    new-instance v1, LQz0;

    iget-object v2, p0, LwS;->c:LxS;

    iget-object v3, v2, LxS;->c:LTs;

    const-string v4, "settings"

    invoke-static {v3, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object p1, v1, LQz0;->a:Ljava/lang/Object;

    new-instance p1, Landroid/net/Uri$Builder;

    invoke-direct {p1}, Landroid/net/Uri$Builder;-><init>()V

    const-string v4, "ws"

    invoke-virtual {p1, v4}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    move-result-object p1

    invoke-virtual {v3}, LTs;->Y()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v4}, Landroid/net/Uri$Builder;->encodedAuthority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    move-result-object p1

    const-string v4, "message"

    invoke-virtual {p1, v4}, Landroid/net/Uri$Builder;->appendPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    move-result-object p1

    const-string v4, "device"

    invoke-static {}, LV81;->k()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1, v4, v5}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    move-result-object p1

    iget-object v3, v3, LTs;->d:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    const-string v4, "app"

    invoke-virtual {p1, v4, v3}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    move-result-object p1

    const-string v3, "clientid"

    iget-object v4, p0, LwS;->b:Ljava/lang/String;

    invoke-virtual {p1, v3, v4}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    move-result-object p1

    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    move-result-object p1

    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v3, "toString(...)"

    invoke-static {p1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v3, LWD1;

    invoke-direct {v3, p1, v1, v0}, LWD1;-><init>(Ljava/lang/String;LQz0;LX81;)V

    iput-object v3, v1, LQz0;->b:Ljava/lang/Object;

    iget-object p1, v1, LQz0;->b:Ljava/lang/Object;

    check-cast p1, LWD1;

    invoke-virtual {p1}, LWD1;->a()V

    iput-object v1, v2, LxS;->h:LQz0;

    const/4 p1, 0x0

    return-object p1
.end method
