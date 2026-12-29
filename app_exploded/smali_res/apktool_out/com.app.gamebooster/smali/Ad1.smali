.class public final LAd1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZi;
.implements Lyh;
.implements Lvd1;
.implements Lom2;
.implements LO01;


# static fields
.field public static final d:[B

.field public static final e:[B


# instance fields
.field public a:I

.field public b:I

.field public c:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/16 v0, 0x2f

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    sput-object v0, LAd1;->d:[B

    const/16 v0, 0x2c

    new-array v0, v0, [B

    fill-array-data v0, :array_1

    sput-object v0, LAd1;->e:[B

    return-void

    nop

    :array_0
    .array-data 1
        0x4ft
        0x67t
        0x67t
        0x53t
        0x0t
        0x2t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x1ct
        -0x2bt
        -0x3bt
        -0x9t
        0x1t
        0x13t
        0x4ft
        0x70t
        0x75t
        0x73t
        0x48t
        0x65t
        0x61t
        0x64t
        0x1t
        0x2t
        0x38t
        0x1t
        -0x80t
        -0x45t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
    .end array-data

    :array_1
    .array-data 1
        0x4ft
        0x67t
        0x67t
        0x53t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x1t
        0x0t
        0x0t
        0x0t
        0xbt
        -0x67t
        0x57t
        0x53t
        0x1t
        0x10t
        0x4ft
        0x70t
        0x75t
        0x73t
        0x54t
        0x61t
        0x67t
        0x73t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
    .end array-data
.end method

.method public constructor <init>(IILNY;)V
    .locals 2

    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    iput p1, p0, LAd1;->a:I

    .line 23
    iput p2, p0, LAd1;->b:I

    .line 24
    new-instance v0, LRQ1;

    new-instance v1, Lv90;

    invoke-direct {v1, p1, p2, p3}, Lv90;-><init>(IILNY;)V

    invoke-direct {v0, v1}, LRQ1;-><init>(Ll90;)V

    iput-object v0, p0, LAd1;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(IILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LAd1;->a:I

    iput p2, p0, LAd1;->b:I

    iput-object p3, p0, LAd1;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)V
    .locals 6

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LAd1;->c:Ljava/lang/Object;

    const/4 v0, -0x1

    .line 8
    iput v0, p0, LAd1;->b:I

    .line 9
    invoke-static {p2}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object p2

    .line 10
    sget-object v0, LUv1;->h:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p2

    .line 11
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->getIndexCount()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_2

    .line 12
    invoke-virtual {p2, v1}, Landroid/content/res/TypedArray;->getIndex(I)I

    move-result v2

    if-nez v2, :cond_0

    .line 13
    iget v3, p0, LAd1;->a:I

    invoke-virtual {p2, v2, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v2

    iput v2, p0, LAd1;->a:I

    goto :goto_1

    :cond_0
    const/4 v3, 0x1

    if-ne v2, v3, :cond_1

    .line 14
    iget v3, p0, LAd1;->b:I

    invoke-virtual {p2, v2, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v2

    iput v2, p0, LAd1;->b:I

    .line 15
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-virtual {v3, v2}, Landroid/content/res/Resources;->getResourceTypeName(I)Ljava/lang/String;

    move-result-object v3

    .line 16
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    invoke-virtual {v4, v2}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 17
    const-string v4, "layout"

    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    .line 18
    new-instance v3, LiE;

    invoke-direct {v3}, LiE;-><init>()V

    .line 19
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v4

    const/4 v5, 0x0

    invoke-virtual {v4, v2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroidx/constraintlayout/widget/ConstraintLayout;

    invoke-virtual {v3, v2}, LiE;->b(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 20
    :cond_2
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method public constructor <init>(Lvd1;II)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LAd1;->c:Ljava/lang/Object;

    .line 4
    iput p2, p0, LAd1;->a:I

    .line 5
    iput p3, p0, LAd1;->b:I

    return-void
.end method

.method public static v(Ljava/nio/ByteBuffer;JIIZ)V
    .locals 3

    const/16 v0, 0x4f

    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    const/16 v0, 0x67

    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    const/16 v0, 0x53

    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    if-eqz p5, :cond_0

    const/4 p5, 0x2

    goto :goto_0

    :cond_0
    move p5, v0

    :goto_0
    invoke-virtual {p0, p5}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    invoke-virtual {p0, p1, p2}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    invoke-virtual {p0, p3}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    int-to-long p1, p4

    const/16 p3, 0x8

    shr-long p3, p1, p3

    const-wide/16 v1, 0x0

    cmp-long p3, p3, v1

    if-nez p3, :cond_1

    const/4 v0, 0x1

    :cond_1
    const-string p3, "out of range: %s"

    invoke-static {p1, p2, p3, v0}, LCg2;->s(JLjava/lang/String;Z)V

    long-to-int p1, p1

    int-to-byte p1, p1

    invoke-virtual {p0, p1}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    return-void
.end method


# virtual methods
.method public A(I)I
    .locals 2

    iget-object v0, p0, LAd1;->c:Ljava/lang/Object;

    check-cast v0, Lvd1;

    invoke-interface {v0, p1}, Lvd1;->A(I)I

    move-result v0

    if-ltz p1, :cond_0

    iget v1, p0, LAd1;->b:I

    if-gt p1, v1, :cond_0

    iget v1, p0, LAd1;->a:I

    invoke-static {v0, v1, p1}, Lvl2;->c(III)V

    :cond_0
    return v0
.end method

.method public N(I)I
    .locals 2

    iget-object v0, p0, LAd1;->c:Ljava/lang/Object;

    check-cast v0, Lvd1;

    invoke-interface {v0, p1}, Lvd1;->N(I)I

    move-result v0

    if-ltz p1, :cond_0

    iget v1, p0, LAd1;->a:I

    if-gt p1, v1, :cond_0

    iget v1, p0, LAd1;->b:I

    invoke-static {v0, v1, p1}, Lvl2;->b(III)V

    :cond_0
    return v0
.end method

.method public c(III)V
    .locals 2

    iget v0, p0, LAd1;->b:I

    if-nez v0, :cond_0

    iget v0, p0, LAd1;->a:I

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, LAd1;->c:Ljava/lang/Object;

    check-cast v1, Lyh;

    add-int/2addr p1, v0

    add-int/2addr p2, v0

    invoke-interface {v1, p1, p2, p3}, Lyh;->c(III)V

    return-void
.end method

.method public d(II)V
    .locals 2

    iget-object v0, p0, LAd1;->c:Ljava/lang/Object;

    check-cast v0, Lyh;

    iget v1, p0, LAd1;->b:I

    if-nez v1, :cond_0

    iget v1, p0, LAd1;->a:I

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    add-int/2addr p1, v1

    invoke-interface {v0, p1, p2}, Lyh;->d(II)V

    return-void
.end method

.method public e(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    .locals 1

    iget-object v0, p0, LAd1;->c:Ljava/lang/Object;

    check-cast v0, Lyh;

    invoke-interface {v0, p1, p2}, Lyh;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    return-void
.end method

.method public f(ILjava/lang/Object;)V
    .locals 2

    iget-object v0, p0, LAd1;->c:Ljava/lang/Object;

    check-cast v0, Lyh;

    iget v1, p0, LAd1;->b:I

    if-nez v1, :cond_0

    iget v1, p0, LAd1;->a:I

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    add-int/2addr p1, v1

    invoke-interface {v0, p1, p2}, Lyh;->f(ILjava/lang/Object;)V

    return-void
.end method

.method public h()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LAd1;->c:Ljava/lang/Object;

    check-cast v0, Lyh;

    invoke-interface {v0}, Lyh;->h()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public i()I
    .locals 1

    iget v0, p0, LAd1;->b:I

    return v0
.end method

.method public j()I
    .locals 2

    iget v0, p0, LAd1;->a:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_0

    iget-object v0, p0, LAd1;->c:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedIntToInt()I

    move-result v0

    :cond_0
    return v0
.end method

.method public k()I
    .locals 1

    iget v0, p0, LAd1;->a:I

    return v0
.end method

.method public m(ILjava/lang/Object;)V
    .locals 2

    iget-object v0, p0, LAd1;->c:Ljava/lang/Object;

    check-cast v0, Lyh;

    iget v1, p0, LAd1;->b:I

    if-nez v1, :cond_0

    iget v1, p0, LAd1;->a:I

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    add-int/2addr p1, v1

    invoke-interface {v0, p1, p2}, Lyh;->m(ILjava/lang/Object;)V

    return-void
.end method

.method public n(Ljava/lang/Object;)V
    .locals 1

    iget v0, p0, LAd1;->b:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, LAd1;->b:I

    iget-object v0, p0, LAd1;->c:Ljava/lang/Object;

    check-cast v0, Lyh;

    invoke-interface {v0, p1}, Lyh;->n(Ljava/lang/Object;)V

    return-void
.end method

.method public o()V
    .locals 1

    iget-object v0, p0, LAd1;->c:Ljava/lang/Object;

    check-cast v0, Lyh;

    invoke-interface {v0}, Lyh;->o()V

    return-void
.end method

.method public p()I
    .locals 1

    iget v0, p0, LAd1;->a:I

    return v0
.end method

.method public q(JLpd;Lpd;Lpd;)Lpd;
    .locals 7

    iget-object v0, p0, LAd1;->c:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, LRQ1;

    move-wide v2, p1

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    invoke-virtual/range {v1 .. v6}, LRQ1;->q(JLpd;Lpd;Lpd;)Lpd;

    move-result-object p1

    return-object p1
.end method

.method public r()V
    .locals 1

    iget v0, p0, LAd1;->b:I

    if-lez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    const-string v0, "OffsetApplier up called with no corresponding down"

    invoke-static {v0}, LgC;->a(Ljava/lang/String;)V

    :cond_1
    iget v0, p0, LAd1;->b:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, LAd1;->b:I

    iget-object v0, p0, LAd1;->c:Ljava/lang/Object;

    check-cast v0, Lyh;

    invoke-interface {v0}, Lyh;->r()V

    return-void
.end method

.method public s()I
    .locals 1

    iget v0, p0, LAd1;->b:I

    return v0
.end method

.method public t(JLpd;Lpd;Lpd;)Lpd;
    .locals 7

    iget-object v0, p0, LAd1;->c:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, LRQ1;

    move-wide v2, p1

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    invoke-virtual/range {v1 .. v6}, LRQ1;->t(JLpd;Lpd;Lpd;)Lpd;

    move-result-object p1

    return-object p1
.end method

.method public u(Lup2;Landroid/graphics/Rect;Landroid/graphics/Rect;Z)V
    .locals 8

    const-string v0, "targetRect"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "thresholdRect"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LAd1;->c:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/uimanager/events/EventDispatcher;

    new-instance v1, Lvp2;

    iget v2, p0, LAd1;->b:I

    iget v3, p0, LAd1;->a:I

    move-object v4, p1

    move-object v5, p2

    move-object v6, p3

    move v7, p4

    invoke-direct/range {v1 .. v7}, Lvp2;-><init>(IILup2;Landroid/graphics/Rect;Landroid/graphics/Rect;Z)V

    invoke-interface {v0, v1}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    return-void
.end method
