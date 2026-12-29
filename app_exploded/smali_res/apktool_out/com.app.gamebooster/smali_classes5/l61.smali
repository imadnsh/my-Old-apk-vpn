.class public final synthetic Ll61;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/I1;
.implements Lio/sentry/F2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0

    iput p3, p0, Ll61;->a:I

    iput-object p1, p0, Ll61;->b:Ljava/lang/String;

    iput-object p2, p0, Ll61;->c:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lio/sentry/g;Lio/sentry/L;)Lio/sentry/g;
    .locals 4

    iget-object p2, p0, Ll61;->b:Ljava/lang/String;

    iget-object v0, p0, Ll61;->c:Ljava/lang/String;

    const-string v1, "url"

    iget-object v2, p1, Lio/sentry/g;->f:Ljava/util/Map;

    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Ljava/lang/String;

    if-eqz v2, :cond_0

    check-cast v1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    const-string v1, ""

    :goto_0
    const-string v2, "http"

    iget-object v3, p1, Lio/sentry/g;->e:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    if-eqz p2, :cond_1

    invoke-virtual {v1, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p2

    if-nez p2, :cond_2

    :cond_1
    if-eqz v0, :cond_3

    invoke-virtual {v1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_3

    :cond_2
    const/4 p1, 0x0

    :cond_3
    return-object p1
.end method

.method public h(Lio/sentry/f0;)V
    .locals 2

    iget v0, p0, Ll61;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Ll61;->b:Ljava/lang/String;

    iget-object v1, p0, Ll61;->c:Ljava/lang/String;

    invoke-interface {p1, v0, v1}, Lio/sentry/f0;->m(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Ll61;->b:Ljava/lang/String;

    iget-object v1, p0, Ll61;->c:Ljava/lang/String;

    invoke-interface {p1, v1, v0}, Lio/sentry/f0;->u(Ljava/lang/Object;Ljava/lang/String;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Ll61;->b:Ljava/lang/String;

    iget-object v1, p0, Ll61;->c:Ljava/lang/String;

    invoke-interface {p1, v0, v1}, Lio/sentry/f0;->q(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :pswitch_2
    iget-object v0, p0, Ll61;->b:Ljava/lang/String;

    iget-object v1, p0, Ll61;->c:Ljava/lang/String;

    invoke-static {v0, v1, p1}, Lcom/app/gamebooster/turbomodule/platform/NativePlatformModule;->g(Ljava/lang/String;Ljava/lang/String;Lio/sentry/f0;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
