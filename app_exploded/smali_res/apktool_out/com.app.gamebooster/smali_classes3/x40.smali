.class public final Lx40;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lz40;


# direct methods
.method public synthetic constructor <init>(Lz40;I)V
    .locals 0

    iput p2, p0, Lx40;->a:I

    iput-object p1, p0, Lx40;->b:Lz40;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    iget v0, p0, Lx40;->a:I

    sget-object v1, LTi2;->a:LTi2;

    iget-object v2, p0, Lx40;->b:Lz40;

    packed-switch v0, :pswitch_data_0

    iget-object v0, v2, Lz40;->d:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LDc0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v2, Lz40;->e:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LKF;

    check-cast v0, Lfz1;

    const/4 v3, 0x0

    iput-object v3, v0, Lfz1;->a:Lokhttp3/JavaNetCookieJar;

    :try_start_0
    iget-object v0, v2, Lz40;->f:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LSG;

    new-instance v2, Lexpo/modules/core/errors/ModuleDestroyedException;

    const/4 v3, 0x0

    invoke-direct {v2, v3}, Lexpo/modules/core/errors/ModuleDestroyedException;-><init>(I)V

    invoke-static {v0, v2}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const-string v0, "z40"

    const-string v2, "The scope does not have a job in it"

    invoke-static {v0, v2}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    return-object v1

    :pswitch_0
    iget-object v0, v2, Lz40;->e:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LKF;

    new-instance v3, Lokhttp3/JavaNetCookieJar;

    iget-object v2, v2, Lz40;->d:Lv42;

    invoke-virtual {v2}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LDc0;

    invoke-direct {v3, v2}, Lokhttp3/JavaNetCookieJar;-><init>(Ljava/net/CookieHandler;)V

    check-cast v0, Lfz1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v3, v0, Lfz1;->a:Lokhttp3/JavaNetCookieJar;

    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
