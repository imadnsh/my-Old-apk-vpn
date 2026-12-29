.class public final LQr2;
.super LEe;
.source "SourceFile"


# instance fields
.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0

    iput p3, p0, LQr2;->e:I

    const/4 p3, 0x2

    invoke-direct {p0, p1, p2, p3}, LEe;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public final b()Z
    .locals 2

    iget v0, p0, LQr2;->e:I

    const/4 v1, 0x0

    packed-switch v0, :pswitch_data_0

    const-string v0, "MULTI_PROFILE"

    invoke-static {v0}, LOr2;->b(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-super {p0}, LFe;->b()Z

    move-result v1

    :goto_0
    return v1

    :pswitch_0
    invoke-super {p0}, LFe;->b()Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    const-string v0, "MULTI_PROCESS"

    invoke-static {v0}, LOr2;->b(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_3

    sget-boolean v0, LMr2;->a:Z

    sget-object v0, LRr2;->e:LEe;

    invoke-virtual {v0}, LFe;->b()Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object v0, LTr2;->a:Lls2;

    invoke-interface {v0}, Lls2;->getStatics()Lorg/chromium/support_lib_boundary/StaticsBoundaryInterface;

    move-result-object v0

    invoke-interface {v0}, Lorg/chromium/support_lib_boundary/StaticsBoundaryInterface;->isMultiProcessEnabled()Z

    move-result v1

    goto :goto_1

    :cond_2
    invoke-static {}, LRr2;->a()Ljava/lang/UnsupportedOperationException;

    move-result-object v0

    throw v0

    :cond_3
    :goto_1
    return v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
