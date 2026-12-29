.class public final Lz80;
.super Leo1;
.source "SourceFile"


# instance fields
.field public final synthetic f:I


# direct methods
.method public constructor <init>(III)V
    .locals 4

    iput p3, p0, Lz80;->f:I

    packed-switch p3, :pswitch_data_0

    invoke-direct {p0}, Leo1;-><init>()V

    int-to-long v0, p1

    const/16 p1, 0x20

    shl-long/2addr v0, p1

    int-to-long p1, p2

    const-wide v2, 0xffffffffL

    and-long/2addr p1, v2

    or-long/2addr p1, v0

    invoke-virtual {p0, p1, p2}, Leo1;->r0(J)V

    return-void

    :pswitch_0
    invoke-direct {p0}, Leo1;-><init>()V

    int-to-long v0, p1

    const/16 p1, 0x20

    shl-long/2addr v0, p1

    int-to-long p1, p2

    const-wide v2, 0xffffffffL

    and-long/2addr p1, v2

    or-long/2addr p1, v0

    invoke-virtual {p0, p1, p2}, Leo1;->r0(J)V

    return-void

    :pswitch_1
    invoke-direct {p0}, Leo1;-><init>()V

    int-to-long v0, p1

    const/16 p1, 0x20

    shl-long/2addr v0, p1

    int-to-long p1, p2

    const-wide v2, 0xffffffffL

    and-long/2addr p1, v2

    or-long/2addr p1, v0

    invoke-virtual {p0, p1, p2}, Leo1;->r0(J)V

    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final t0(JFLkotlin/jvm/functions/Function1;)V
    .locals 0

    return-void
.end method

.method private final u0(JFLkotlin/jvm/functions/Function1;)V
    .locals 0

    return-void
.end method

.method private final v0(JFLkotlin/jvm/functions/Function1;)V
    .locals 0

    return-void
.end method


# virtual methods
.method public final q0(JFLkotlin/jvm/functions/Function1;)V
    .locals 0

    iget p1, p0, Lz80;->f:I

    return-void
.end method
