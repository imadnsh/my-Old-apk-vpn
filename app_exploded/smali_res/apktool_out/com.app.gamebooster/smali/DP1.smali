.class public final synthetic LDP1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ld02;


# direct methods
.method public synthetic constructor <init>(Ld02;I)V
    .locals 0

    iput p2, p0, LDP1;->a:I

    iput-object p1, p0, LDP1;->b:Ld02;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget v0, p0, LDP1;->a:I

    iget-object v1, p0, LDP1;->b:Ld02;

    packed-switch v0, :pswitch_data_0

    sget-object v0, LGP1;->a:Lmd;

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lsd1;

    iget-wide v0, v0, Lsd1;->a:J

    new-instance v2, Lsd1;

    invoke-direct {v2, v0, v1}, Lsd1;-><init>(J)V

    return-object v2

    :pswitch_0
    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lsd1;

    iget-wide v0, v0, Lsd1;->a:J

    new-instance v2, Lsd1;

    invoke-direct {v2, v0, v1}, Lsd1;-><init>(J)V

    return-object v2

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
