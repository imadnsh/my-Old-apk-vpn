.class public final synthetic LeM0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LgM0;


# direct methods
.method public synthetic constructor <init>(LgM0;I)V
    .locals 0

    iput p2, p0, LeM0;->a:I

    iput-object p1, p0, LeM0;->b:LgM0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LeM0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LeM0;->b:LgM0;

    iget-object v1, v0, LgM0;->b:LZL0;

    invoke-interface {v1}, LZL0;->d()I

    move-result v1

    iget-object v0, v0, LgM0;->b:LZL0;

    invoke-interface {v0}, LZL0;->a()I

    move-result v0

    sub-int/2addr v1, v0

    int-to-float v0, v1

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LeM0;->b:LgM0;

    iget-object v0, v0, LgM0;->b:LZL0;

    invoke-interface {v0}, LZL0;->b()F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, p0, LeM0;->b:LgM0;

    iget-object v0, v0, LgM0;->b:LZL0;

    invoke-interface {v0}, LZL0;->e()F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
