.class public final Lcl0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LAS1;


# static fields
.field public static final b:Lcl0;

.field public static final c:Lcl0;


# instance fields
.field public final synthetic a:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    new-instance v0, Lcl0;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcl0;-><init>(I)V

    sput-object v0, Lcl0;->b:Lcl0;

    new-instance v0, Lcl0;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lcl0;-><init>(I)V

    sput-object v0, Lcl0;->c:Lcl0;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, Lcl0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final createOutline-Pq9zytI(JLbJ0;LcR;)Lvh1;
    .locals 5

    iget p3, p0, Lcl0;->a:I

    packed-switch p3, :pswitch_data_0

    new-instance p3, Lth1;

    const-wide/16 v0, 0x0

    invoke-static {v0, v1, p1, p2}, LUv2;->g(JJ)LiE1;

    move-result-object p1

    invoke-direct {p3, p1}, Lth1;-><init>(LiE1;)V

    return-object p3

    :pswitch_0
    sget p3, LZx;->a:F

    invoke-interface {p4, p3}, LcR;->G(F)I

    move-result p3

    int-to-float p3, p3

    new-instance p4, Lth1;

    new-instance v0, LiE1;

    neg-float v1, p3

    const/16 v2, 0x20

    shr-long v2, p1, v2

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    add-float/2addr v2, p3

    const-wide v3, 0xffffffffL

    and-long/2addr p1, v3

    long-to-int p1, p1

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    const/4 p2, 0x0

    invoke-direct {v0, v1, p2, v2, p1}, LiE1;-><init>(FFFF)V

    invoke-direct {p4, v0}, Lth1;-><init>(LiE1;)V

    return-object p4

    :pswitch_1
    sget p3, LZx;->a:F

    invoke-interface {p4, p3}, LcR;->G(F)I

    move-result p3

    int-to-float p3, p3

    new-instance p4, Lth1;

    new-instance v0, LiE1;

    neg-float v1, p3

    const/16 v2, 0x20

    shr-long v2, p1, v2

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    const-wide v3, 0xffffffffL

    and-long/2addr p1, v3

    long-to-int p1, p1

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    add-float/2addr p1, p3

    const/4 p2, 0x0

    invoke-direct {v0, p2, v1, v2, p1}, LiE1;-><init>(FFFF)V

    invoke-direct {p4, v0}, Lth1;-><init>(LiE1;)V

    return-object p4

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    iget v0, p0, Lcl0;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    const-string v0, "RectangleShape"

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method
