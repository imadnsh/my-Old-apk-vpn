.class public LHw0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LSH1;
.implements LfE1;
.implements Lxr1;
.implements LZZ;
.implements LZl1;
.implements Lax;
.implements Lou;
.implements LQn;


# static fields
.field public static final d:[I


# instance fields
.field public final synthetic a:I

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const v0, 0x101013b

    const v1, 0x101013c

    filled-new-array {v0, v1}, [I

    move-result-object v0

    sput-object v0, LHw0;->d:[I

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    iput p1, p0, LHw0;->a:I

    packed-switch p1, :pswitch_data_0

    .line 4
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LHw0;->b:Ljava/lang/Object;

    .line 6
    new-instance p1, LQ71;

    const/16 v0, 0xd

    invoke-direct {p1, v0}, LQ71;-><init>(I)V

    iput-object p1, p0, LHw0;->c:Ljava/lang/Object;

    return-void

    .line 7
    :pswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    new-instance p1, LO31;

    invoke-direct {p1}, LO31;-><init>()V

    .line 9
    iput-object p1, p0, LHw0;->b:Ljava/lang/Object;

    .line 10
    new-instance p1, LO31;

    invoke-direct {p1}, LO31;-><init>()V

    .line 11
    iput-object p1, p0, LHw0;->c:Ljava/lang/Object;

    return-void

    .line 12
    :pswitch_2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    iput-object p1, p0, LHw0;->b:Ljava/lang/Object;

    .line 14
    new-instance p1, Lbi;

    const/4 v0, 0x0

    .line 15
    invoke-direct {p1, v0}, LcU1;-><init>(I)V

    .line 16
    iput-object p1, p0, LHw0;->c:Ljava/lang/Object;

    return-void

    .line 17
    :pswitch_3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    new-instance p1, LKU0;

    .line 19
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 20
    iput-object p1, p0, LHw0;->b:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 21
    iput-object p1, p0, LHw0;->c:Ljava/lang/Object;

    return-void

    :pswitch_data_0
    .packed-switch 0x15
        :pswitch_3
        :pswitch_0
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public constructor <init>(II)V
    .locals 1

    const/16 v0, 0x10

    iput v0, p0, LHw0;->a:I

    .line 90
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 91
    filled-new-array {p1, p2}, [I

    move-result-object p1

    iput-object p1, p0, LHw0;->b:Ljava/lang/Object;

    const/4 p1, 0x2

    .line 92
    new-array p1, p1, [F

    fill-array-data p1, :array_0

    iput-object p1, p0, LHw0;->c:Ljava/lang/Object;

    return-void

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public constructor <init>(III)V
    .locals 1

    const/16 v0, 0x10

    iput v0, p0, LHw0;->a:I

    .line 93
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 94
    filled-new-array {p1, p2, p3}, [I

    move-result-object p1

    iput-object p1, p0, LHw0;->b:Ljava/lang/Object;

    const/4 p1, 0x3

    .line 95
    new-array p1, p1, [F

    fill-array-data p1, :array_0

    iput-object p1, p0, LHw0;->c:Ljava/lang/Object;

    return-void

    :array_0
    .array-data 4
        0x0
        0x3f000000    # 0.5f
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LHw0;->a:I

    iput-object p2, p0, LHw0;->b:Ljava/lang/Object;

    iput-object p3, p0, LHw0;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(IZ)V
    .locals 0

    .line 2
    iput p1, p0, LHw0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(LQz0;Ljava/lang/Object;)V
    .locals 1

    const/16 v0, 0x12

    iput v0, p0, LHw0;->a:I

    .line 81
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 82
    const-string v0, "id"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    iput-object p1, p0, LHw0;->b:Ljava/lang/Object;

    iput-object p2, p0, LHw0;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LSM;)V
    .locals 1

    const/16 v0, 0xb

    iput v0, p0, LHw0;->a:I

    .line 96
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 97
    iput-object p1, p0, LHw0;->b:Ljava/lang/Object;

    .line 98
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, LHw0;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LTh1;)V
    .locals 1

    const/16 v0, 0x14

    iput v0, p0, LHw0;->a:I

    .line 22
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 23
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LHw0;->b:Ljava/lang/Object;

    .line 24
    iput-object p1, p0, LHw0;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 4

    const/4 v0, 0x7

    iput v0, p0, LHw0;->a:I

    .line 57
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 58
    const-class v0, LHW0;

    .line 59
    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v0

    const v1, 0x7f0403b0

    .line 60
    invoke-static {p1, v1, v0}, LK8;->k0(Landroid/content/Context;ILjava/lang/String;)Landroid/util/TypedValue;

    move-result-object v0

    iget v0, v0, Landroid/util/TypedValue;->data:I

    .line 61
    sget-object v1, LRv1;->r:[I

    .line 62
    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    move-result-object v0

    const/4 v1, 0x4

    const/4 v2, 0x0

    .line 63
    invoke-virtual {v0, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v1

    .line 64
    invoke-static {v1, p1}, Lbz2;->z(ILandroid/content/Context;)Lbz2;

    const/4 v1, 0x2

    .line 65
    invoke-virtual {v0, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v1

    .line 66
    invoke-static {v1, p1}, Lbz2;->z(ILandroid/content/Context;)Lbz2;

    const/4 v1, 0x3

    .line 67
    invoke-virtual {v0, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v1

    .line 68
    invoke-static {v1, p1}, Lbz2;->z(ILandroid/content/Context;)Lbz2;

    const/4 v1, 0x5

    .line 69
    invoke-virtual {v0, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v1

    .line 70
    invoke-static {v1, p1}, Lbz2;->z(ILandroid/content/Context;)Lbz2;

    const/4 v1, 0x7

    .line 71
    invoke-static {p1, v0, v1}, LYI;->k(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    move-result-object v1

    const/16 v3, 0x9

    .line 72
    invoke-virtual {v0, v3, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    .line 73
    invoke-static {v3, p1}, Lbz2;->z(ILandroid/content/Context;)Lbz2;

    move-result-object v3

    iput-object v3, p0, LHw0;->b:Ljava/lang/Object;

    const/16 v3, 0x8

    .line 74
    invoke-virtual {v0, v3, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    .line 75
    invoke-static {v3, p1}, Lbz2;->z(ILandroid/content/Context;)Lbz2;

    const/16 v3, 0xa

    .line 76
    invoke-virtual {v0, v3, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v2

    .line 77
    invoke-static {v2, p1}, Lbz2;->z(ILandroid/content/Context;)Lbz2;

    move-result-object p1

    iput-object p1, p0, LHw0;->c:Ljava/lang/Object;

    .line 78
    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    .line 79
    invoke-virtual {v1}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result v1

    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 80
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method public constructor <init>(Landroid/view/View;)V
    .locals 2

    const/4 v0, 0x0

    iput v0, p0, LHw0;->a:I

    .line 52
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LHw0;->b:Ljava/lang/Object;

    .line 53
    sget-object p1, LOM0;->c:LOM0;

    new-instance v0, LfG;

    const/16 v1, 0x9

    invoke-direct {v0, p0, v1}, LfG;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1, v0}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LHw0;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/widget/EditText;)V
    .locals 1

    const/4 v0, 0x5

    iput v0, p0, LHw0;->a:I

    .line 43
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 44
    iput-object p1, p0, LHw0;->b:Ljava/lang/Object;

    .line 45
    new-instance v0, LxZ1;

    invoke-direct {v0, p1}, LxZ1;-><init>(Landroid/widget/EditText;)V

    iput-object v0, p0, LHw0;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroidx/fragment/app/x;)V
    .locals 1

    const/16 v0, 0xf

    iput v0, p0, LHw0;->a:I

    .line 31
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LHw0;->b:Ljava/lang/Object;

    .line 32
    new-instance p1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object p1, p0, LHw0;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroidx/media3/common/util/TimestampAdjuster;)V
    .locals 1

    const/16 v0, 0x1c

    iput v0, p0, LHw0;->a:I

    .line 54
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 55
    iput-object p1, p0, LHw0;->b:Ljava/lang/Object;

    .line 56
    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {p1}, Landroidx/media3/common/util/ParsableByteArray;-><init>()V

    iput-object p1, p0, LHw0;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;LuF;)V
    .locals 2

    const/16 v0, 0xa

    iput v0, p0, LHw0;->a:I

    .line 46
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 47
    iput-object p2, p0, LHw0;->b:Ljava/lang/Object;

    .line 48
    sget-object p2, LLG0;->a:LLG0;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    const-string p2, "getApplicationContext(...)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    sget-object p2, LLG0;->c:LXq1;

    sget-object v0, LLG0;->b:[LqF0;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    invoke-virtual {p2, p1, v0}, LXq1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LTJ;

    .line 51
    iput-object p1, p0, LHw0;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LhZ0;Ldm;)V
    .locals 1

    const/16 v0, 0x16

    iput v0, p0, LHw0;->a:I

    const-string v0, "pooledByteStreams"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 29
    iput-object p1, p0, LHw0;->b:Ljava/lang/Object;

    .line 30
    iput-object p2, p0, LHw0;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 3
    iput p2, p0, LHw0;->a:I

    iput-object p1, p0, LHw0;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    .locals 4

    const/16 v0, 0x10

    iput v0, p0, LHw0;->a:I

    .line 84
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 85
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v0

    .line 86
    new-array v1, v0, [I

    iput-object v1, p0, LHw0;->b:Ljava/lang/Object;

    .line 87
    new-array v1, v0, [F

    iput-object v1, p0, LHw0;->c:Ljava/lang/Object;

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    .line 88
    iget-object v2, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v2, [I

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    aput v3, v2, v1

    .line 89
    iget-object v2, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v2, [F

    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Float;

    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    move-result v3

    aput v3, v2, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 1

    const/16 v0, 0x9

    iput v0, p0, LHw0;->a:I

    .line 25
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 26
    iput-object p1, p0, LHw0;->b:Ljava/lang/Object;

    .line 27
    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object p1, p0, LHw0;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lrl;)V
    .locals 1

    const/16 v0, 0x1a

    iput v0, p0, LHw0;->a:I

    .line 39
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LHw0;->b:Ljava/lang/Object;

    .line 40
    new-instance p1, Ldj;

    const/4 v0, 0x0

    .line 41
    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 42
    iput-object p1, p0, LHw0;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ls11;LTs;)V
    .locals 1

    const/4 v0, 0x4

    iput v0, p0, LHw0;->a:I

    const-string v0, "module"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "notFoundClasses"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LHw0;->b:Ljava/lang/Object;

    iput-object p2, p0, LHw0;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LwU1;)V
    .locals 1

    const/16 v0, 0x15

    iput v0, p0, LHw0;->a:I

    .line 34
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 35
    new-instance v0, LKU0;

    .line 36
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 37
    iput-object v0, p0, LHw0;->b:Ljava/lang/Object;

    .line 38
    iput-object p1, p0, LHw0;->c:Ljava/lang/Object;

    return-void
.end method

.method public static e(Landroid/graphics/ImageDecoder$Source;IILBg1;)Lzc;
    .locals 1

    new-instance v0, LmP;

    invoke-direct {v0, p1, p2, p3}, LmP;-><init>(IILBg1;)V

    invoke-static {p0, v0}, LP2;->g(Landroid/graphics/ImageDecoder$Source;LmP;)Landroid/graphics/drawable/Drawable;

    move-result-object p0

    invoke-static {p0}, LP2;->x(Landroid/graphics/drawable/Drawable;)Z

    move-result p1

    if-eqz p1, :cond_0

    new-instance p1, Lzc;

    invoke-static {p0}, LP2;->f(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/AnimatedImageDrawable;

    move-result-object p0

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, Lzc;-><init>(Ljava/lang/Object;I)V

    return-object p1

    :cond_0
    new-instance p1, Ljava/io/IOException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Received unexpected drawable type for animated image, failing: "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public A(Ljava/lang/Class;)Ljava/lang/Object;
    .locals 2

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_1

    iget-object v1, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v1, Lkotlin/jvm/functions/Function1;

    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0, p1, v1}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    return-object v1

    :cond_0
    return-object p1

    :cond_1
    return-object v1
.end method

.method public B(Ljava/lang/String;)Lwr1;
    .locals 8

    const-string v0, "service"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, ":u"

    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lgw2;->Z(Ljava/lang/String;)LZq1;

    move-result-object v0

    new-instance v1, LCK;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LCK;-><init>(LHw0;LyF;)V

    iget-object v3, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v3, LuF;

    iget-object v4, v3, LuF;->a:LHG;

    new-instance v5, LBK;

    invoke-direct {v5, v1, v2}, LBK;-><init>(Lkotlin/jvm/functions/Function1;LyF;)V

    invoke-static {v4, v5}, Lth0;->T(LHG;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lbr1;

    invoke-virtual {v1, v0}, Lbr1;->b(LZq1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-static {v0, v1}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    const-string v4, ":p"

    invoke-virtual {p1, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lgw2;->Z(Ljava/lang/String;)LZq1;

    move-result-object v4

    new-instance v5, LCK;

    invoke-direct {v5, p0, v2}, LCK;-><init>(LHw0;LyF;)V

    iget-object v6, v3, LuF;->a:LHG;

    new-instance v7, LBK;

    invoke-direct {v7, v5, v2}, LBK;-><init>(Lkotlin/jvm/functions/Function1;LyF;)V

    invoke-static {v6, v7}, Lth0;->T(LHG;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lbr1;

    invoke-virtual {v5, v4}, Lbr1;->b(LZq1;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    if-eqz v4, :cond_1

    invoke-static {v4, v1}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    move-result-object v1

    goto :goto_1

    :cond_1
    move-object v1, v2

    :goto_1
    const-string v4, ":c"

    invoke-virtual {p1, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lgw2;->Z(Ljava/lang/String;)LZq1;

    move-result-object p1

    new-instance v4, LCK;

    invoke-direct {v4, p0, v2}, LCK;-><init>(LHw0;LyF;)V

    iget-object v3, v3, LuF;->a:LHG;

    new-instance v5, LBK;

    invoke-direct {v5, v4, v2}, LBK;-><init>(Lkotlin/jvm/functions/Function1;LyF;)V

    invoke-static {v3, v5}, Lth0;->T(LHG;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lbr1;

    invoke-virtual {v3, p1}, Lbr1;->b(LZq1;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    if-eqz v0, :cond_3

    if-eqz v1, :cond_3

    if-nez p1, :cond_2

    goto :goto_2

    :cond_2
    new-instance v2, Lwr1;

    invoke-direct {v2, p1, v0, v1}, Lwr1;-><init>(Ljava/lang/String;[B[B)V

    :cond_3
    :goto_2
    return-object v2
.end method

.method public varargs C([Ljava/lang/Object;)Lo50;
    .locals 4

    iget-object v0, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    move-object v1, v2

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    :try_start_1
    iget-object v1, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v1, LSM;

    invoke-virtual {v1}, LSM;->a()Ljava/lang/reflect/Constructor;

    move-result-object v1
    :try_end_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    monitor-exit v0

    goto :goto_1

    :catch_0
    move-exception p1

    new-instance v1, Ljava/lang/RuntimeException;

    const-string v2, "Error instantiating extension"

    invoke-direct {v1, v2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1

    :catch_1
    iget-object v1, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v3, 0x1

    invoke-virtual {v1, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_0

    :goto_1
    if-nez v1, :cond_1

    return-object v2

    :cond_1
    :try_start_3
    invoke-virtual {v1, p1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lo50;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    return-object p1

    :catch_2
    move-exception p1

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Unexpected error creating extractor"

    invoke-direct {v0, v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :goto_2
    :try_start_4
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    throw p1
.end method

.method public D()Landroid/view/inputmethod/InputMethodManager;
    .locals 1

    iget-object v0, p0, LHw0;->c:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    return-object v0
.end method

.method public E(Landroid/text/method/KeyListener;)Landroid/text/method/KeyListener;
    .locals 1

    instance-of v0, p1, Landroid/text/method/NumberKeyListener;

    if-nez v0, :cond_3

    iget-object v0, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v0, LxZ1;

    iget-object v0, v0, LxZ1;->b:Ljava/lang/Object;

    check-cast v0, LbA2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v0, p1, LYZ;

    if-eqz v0, :cond_0

    return-object p1

    :cond_0
    if-nez p1, :cond_1

    const/4 p1, 0x0

    return-object p1

    :cond_1
    instance-of v0, p1, Landroid/text/method/NumberKeyListener;

    if-eqz v0, :cond_2

    return-object p1

    :cond_2
    new-instance v0, LYZ;

    invoke-direct {v0, p1}, LYZ;-><init>(Landroid/text/method/KeyListener;)V

    return-object v0

    :cond_3
    return-object p1
.end method

.method public F(LKU0;)Ljava/lang/Object;
    .locals 0

    iget-object p1, p0, LHw0;->c:Ljava/lang/Object;

    check-cast p1, LwU1;

    return-object p1
.end method

.method public G(FFLjava/lang/Object;Ljava/lang/Object;FFF)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v0, LKU0;

    iput p1, v0, LKU0;->a:F

    iput p2, v0, LKU0;->b:F

    iput-object p3, v0, LKU0;->f:Ljava/lang/Object;

    iput-object p4, v0, LKU0;->g:Ljava/lang/Object;

    iput p5, v0, LKU0;->c:F

    iput p6, v0, LKU0;->d:F

    iput p7, v0, LKU0;->e:F

    invoke-virtual {p0, v0}, LHw0;->F(LKU0;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public H(Landroid/util/AttributeSet;I)V
    .locals 8

    iget v0, p0, LHw0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v0, Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    sget-object v1, Lcw1;->i:[I

    const/4 v2, 0x0

    invoke-virtual {v0, p1, v1, p2, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    const/16 p2, 0xe

    :try_start_0
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p2

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    invoke-virtual {p0, v1}, LHw0;->P(Z)V

    return-void

    :goto_1
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    throw p2

    :pswitch_0
    iget-object v0, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v0, Landroid/widget/AbsSeekBar;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const/4 v2, 0x0

    sget-object v3, LHw0;->d:[I

    invoke-static {p2, v2, v1, p1, v3}, LpI1;->n(IILandroid/content/Context;Landroid/util/AttributeSet;[I)LpI1;

    move-result-object p1

    invoke-virtual {p1, v2}, LpI1;->i(I)Landroid/graphics/drawable/Drawable;

    move-result-object p2

    const/4 v1, 0x1

    if-eqz p2, :cond_3

    instance-of v3, p2, Landroid/graphics/drawable/AnimationDrawable;

    if-eqz v3, :cond_2

    check-cast p2, Landroid/graphics/drawable/AnimationDrawable;

    invoke-virtual {p2}, Landroid/graphics/drawable/AnimationDrawable;->getNumberOfFrames()I

    move-result v3

    new-instance v4, Landroid/graphics/drawable/AnimationDrawable;

    invoke-direct {v4}, Landroid/graphics/drawable/AnimationDrawable;-><init>()V

    invoke-virtual {p2}, Landroid/graphics/drawable/AnimationDrawable;->isOneShot()Z

    move-result v5

    invoke-virtual {v4, v5}, Landroid/graphics/drawable/AnimationDrawable;->setOneShot(Z)V

    move v5, v2

    :goto_2
    const/16 v6, 0x2710

    if-ge v5, v3, :cond_1

    invoke-virtual {p2, v5}, Landroid/graphics/drawable/AnimationDrawable;->getFrame(I)Landroid/graphics/drawable/Drawable;

    move-result-object v7

    invoke-virtual {p0, v7, v1}, LHw0;->R(Landroid/graphics/drawable/Drawable;Z)Landroid/graphics/drawable/Drawable;

    move-result-object v7

    invoke-virtual {v7, v6}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    invoke-virtual {p2, v5}, Landroid/graphics/drawable/AnimationDrawable;->getDuration(I)I

    move-result v6

    invoke-virtual {v4, v7, v6}, Landroid/graphics/drawable/AnimationDrawable;->addFrame(Landroid/graphics/drawable/Drawable;I)V

    add-int/lit8 v5, v5, 0x1

    goto :goto_2

    :cond_1
    invoke-virtual {v4, v6}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    move-object p2, v4

    :cond_2
    invoke-virtual {v0, p2}, Landroid/widget/ProgressBar;->setIndeterminateDrawable(Landroid/graphics/drawable/Drawable;)V

    :cond_3
    invoke-virtual {p1, v1}, LpI1;->i(I)Landroid/graphics/drawable/Drawable;

    move-result-object p2

    if-eqz p2, :cond_4

    invoke-virtual {p0, p2, v2}, LHw0;->R(Landroid/graphics/drawable/Drawable;Z)Landroid/graphics/drawable/Drawable;

    move-result-object p2

    invoke-virtual {v0, p2}, Landroid/widget/ProgressBar;->setProgressDrawable(Landroid/graphics/drawable/Drawable;)V

    :cond_4
    invoke-virtual {p1}, LpI1;->p()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public I(Landroid/view/inputmethod/InputConnection;Landroid/view/inputmethod/EditorInfo;)LVZ;
    .locals 2

    iget-object v0, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v0, LxZ1;

    if-nez p1, :cond_0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    iget-object v0, v0, LxZ1;->b:Ljava/lang/Object;

    check-cast v0, LbA2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v1, p1, LVZ;

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    new-instance v1, LVZ;

    iget-object v0, v0, LbA2;->a:Ljava/lang/Object;

    check-cast v0, Landroid/widget/EditText;

    invoke-direct {v1, v0, p1, p2}, LVZ;-><init>(Landroid/widget/EditText;Landroid/view/inputmethod/InputConnection;Landroid/view/inputmethod/EditorInfo;)V

    move-object p1, v1

    :goto_0
    check-cast p1, LVZ;

    return-object p1
.end method

.method public J(Lkx;)LZw;
    .locals 3

    const-string v0, "classId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v0, Lty2;

    iget-object v1, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v1, LbS;

    invoke-virtual {v1}, LbS;->c()LMR;

    move-result-object v2

    iget-object v2, v2, LMR;->c:Ljava/lang/Object;

    check-cast v2, LTA1;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, Lo01;->g:Lo01;

    invoke-static {v0, p1, v2}, LC90;->B(Lty2;Lkx;Lo01;)LEF1;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iget-object v2, v0, LEF1;->a:Ljava/lang/Class;

    invoke-static {v2}, LcF1;->a(Ljava/lang/Class;)Lkx;

    move-result-object v2

    invoke-virtual {v2, p1}, Lkx;->equals(Ljava/lang/Object;)Z

    invoke-virtual {v1, v0}, LbS;->g(LEF1;)LZw;

    move-result-object p1

    return-object p1
.end method

.method public K(Ljava/lang/String;)V
    .locals 5

    const-string v0, "Removed the wrong lock, expected to remove: "

    const-string v1, "Cannot release a lock that is not held, safeKey: "

    monitor-enter p0

    :try_start_0
    iget-object v2, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v2, Ljava/util/HashMap;

    invoke-virtual {v2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LoU;

    const-string v3, "Argument must not be null"

    invoke-static {v2, v3}, LH02;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget v3, v2, LoU;->b:I

    const/4 v4, 0x1

    if-lt v3, v4, :cond_3

    sub-int/2addr v3, v4

    iput v3, v2, LoU;->b:I

    if-nez v3, :cond_2

    iget-object v1, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/HashMap;

    invoke-virtual {v1, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LoU;

    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    iget-object p1, p0, LHw0;->c:Ljava/lang/Object;

    check-cast p1, LQ71;

    iget-object v0, p1, LQ71;->a:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayDeque;

    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget-object v3, p1, LQ71;->a:Ljava/lang/Object;

    check-cast v3, Ljava/util/ArrayDeque;

    invoke-virtual {v3}, Ljava/util/ArrayDeque;->size()I

    move-result v3

    const/16 v4, 0xa

    if-ge v3, v4, :cond_0

    iget-object p1, p1, LQ71;->a:Ljava/lang/Object;

    check-cast p1, Ljava/util/ArrayDeque;

    invoke-virtual {p1, v1}, Ljava/util/ArrayDeque;->offer(Ljava/lang/Object;)Z

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    goto :goto_2

    :goto_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    throw p1

    :cond_1
    new-instance v3, Ljava/lang/IllegalStateException;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", but actually removed: "

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", safeKey: "

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v3, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v3

    :catchall_1
    move-exception p1

    goto :goto_3

    :cond_2
    :goto_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    iget-object p1, v2, LoU;->a:Ljava/util/concurrent/locks/ReentrantLock;

    invoke-virtual {p1}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    return-void

    :cond_3
    :try_start_3
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ", interestedThreads: "

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget p1, v2, LoU;->b:I

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :goto_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    throw p1
.end method

.method public L(Ljava/lang/String;)V
    .locals 7

    const-string v0, ":u"

    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lgw2;->Z(Ljava/lang/String;)LZq1;

    move-result-object v3

    const-string v0, ":p"

    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lgw2;->Z(Ljava/lang/String;)LZq1;

    move-result-object v4

    const-string v0, ":c"

    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lgw2;->Z(Ljava/lang/String;)LZq1;

    move-result-object v5

    new-instance v1, LEK;

    const/4 v6, 0x0

    move-object v2, p0

    invoke-direct/range {v1 .. v6}, LEK;-><init>(LHw0;LZq1;LZq1;LZq1;LyF;)V

    iget-object p1, v2, LHw0;->b:Ljava/lang/Object;

    check-cast p1, LuF;

    iget-object p1, p1, LuF;->a:LHG;

    new-instance v0, LBK;

    const/4 v3, 0x0

    invoke-direct {v0, v1, v3}, LBK;-><init>(Lkotlin/jvm/functions/Function1;LyF;)V

    invoke-static {p1, v0}, Lth0;->T(LHG;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    return-void
.end method

.method public M()V
    .locals 2

    iget-object v0, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v0, LRu0;

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    iput-object v0, p0, LHw0;->c:Ljava/lang/Object;

    iget-object v0, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v0, Lj0;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lj0;->y0(Z)V

    :cond_0
    return-void
.end method

.method public N(LtI0;LOt1;Lq41;)LKD;
    .locals 3

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "nameResolver"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LT80;->P:LQ80;

    iget v1, p2, LOt1;->m:I

    invoke-virtual {v0, v1}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iget-object v1, p2, LOt1;->c:LNt1;

    if-nez v1, :cond_0

    const/4 v1, -0x1

    goto :goto_0

    :cond_0
    sget-object v2, LKd;->a:[I

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v1, v2, v1

    :goto_0
    packed-switch v1, :pswitch_data_0

    new-instance p3, Ljava/lang/StringBuilder;

    const-string v0, "Unsupported annotation argument type: "

    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p2, p2, LOt1;->c:LNt1;

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, " (expected "

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 p1, 0x29

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2

    :pswitch_0
    iget-object p2, p2, LOt1;->k:Ljava/util/List;

    const-string v0, "getArrayElementList(...)"

    invoke-static {p2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p2, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p2, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LOt1;

    iget-object v2, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v2, Ls11;

    invoke-interface {v2}, Ls11;->e()LhI0;

    move-result-object v2

    invoke-virtual {v2}, LhI0;->e()LKU1;

    move-result-object v2

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p0, v2, v1, p3}, LHw0;->N(LtI0;LOt1;Lq41;)LKD;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    new-instance p2, Lbh2;

    invoke-direct {p2, v0, p1}, Lbh2;-><init>(Ljava/util/List;LtI0;)V

    return-object p2

    :pswitch_1
    new-instance p1, LSd;

    iget-object p2, p2, LOt1;->j:LRt1;

    const-string v0, "getAnnotation(...)"

    invoke-static {p2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p2, p3}, LHw0;->f(LRt1;Lq41;)LJd;

    move-result-object p2

    invoke-direct {p1, p2}, LKD;-><init>(Ljava/lang/Object;)V

    return-object p1

    :pswitch_2
    new-instance p1, LB10;

    iget v0, p2, LOt1;->h:I

    invoke-static {p3, v0}, Lbv2;->u(Lq41;I)Lkx;

    move-result-object v0

    iget p2, p2, LOt1;->i:I

    invoke-static {p3, p2}, Lbv2;->w(Lq41;I)Lo41;

    move-result-object p2

    invoke-direct {p1, v0, p2}, LB10;-><init>(Lkx;Lo41;)V

    return-object p1

    :pswitch_3
    new-instance p1, LjE0;

    iget v0, p2, LOt1;->h:I

    invoke-static {p3, v0}, Lbv2;->u(Lq41;I)Lkx;

    move-result-object p3

    iget p2, p2, LOt1;->l:I

    invoke-direct {p1, p3, p2}, LjE0;-><init>(Lkx;I)V

    return-object p1

    :pswitch_4
    new-instance p1, Lw12;

    iget p2, p2, LOt1;->g:I

    invoke-interface {p3, p2}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, LKD;-><init>(Ljava/lang/Object;)V

    return-object p1

    :pswitch_5
    new-instance p1, Ltp;

    iget-wide p2, p2, LOt1;->d:J

    const-wide/16 v0, 0x0

    cmp-long p2, p2, v0

    if-eqz p2, :cond_2

    const/4 p2, 0x1

    goto :goto_2

    :cond_2
    const/4 p2, 0x0

    :goto_2
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    invoke-direct {p1, p2}, Ltp;-><init>(Ljava/lang/Object;)V

    return-object p1

    :pswitch_6
    new-instance p1, Ltp;

    iget-wide p2, p2, LOt1;->f:D

    invoke-direct {p1, p2, p3}, Ltp;-><init>(D)V

    return-object p1

    :pswitch_7
    new-instance p1, Ltp;

    iget p2, p2, LOt1;->e:F

    invoke-direct {p1, p2}, Ltp;-><init>(F)V

    return-object p1

    :pswitch_8
    iget-wide p1, p2, LOt1;->d:J

    if-eqz v0, :cond_3

    new-instance p3, LAh2;

    invoke-direct {p3, p1, p2}, LAh2;-><init>(J)V

    return-object p3

    :cond_3
    new-instance p3, LTT0;

    invoke-direct {p3, p1, p2}, LTT0;-><init>(J)V

    return-object p3

    :pswitch_9
    iget-wide p1, p2, LOt1;->d:J

    long-to-int p1, p1

    if-eqz v0, :cond_4

    new-instance p2, LAh2;

    invoke-direct {p2, p1}, LAh2;-><init>(I)V

    return-object p2

    :cond_4
    new-instance p2, LIx0;

    invoke-direct {p2, p1}, LIx0;-><init>(I)V

    return-object p2

    :pswitch_a
    iget-wide p1, p2, LOt1;->d:J

    long-to-int p1, p1

    int-to-short p1, p1

    if-eqz v0, :cond_5

    new-instance p2, LAh2;

    invoke-direct {p2, p1}, LAh2;-><init>(S)V

    return-object p2

    :cond_5
    new-instance p2, LST1;

    invoke-direct {p2, p1}, LST1;-><init>(S)V

    return-object p2

    :pswitch_b
    new-instance p1, Ldw;

    iget-wide p2, p2, LOt1;->d:J

    long-to-int p2, p2

    int-to-char p2, p2

    invoke-static {p2}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    move-result-object p2

    invoke-direct {p1, p2}, LKD;-><init>(Ljava/lang/Object;)V

    return-object p1

    :pswitch_c
    iget-wide p1, p2, LOt1;->d:J

    long-to-int p1, p1

    int-to-byte p1, p1

    if-eqz v0, :cond_6

    new-instance p2, LAh2;

    invoke-direct {p2, p1}, LAh2;-><init>(B)V

    return-object p2

    :cond_6
    new-instance p2, Lws;

    invoke-direct {p2, p1}, Lws;-><init>(B)V

    return-object p2

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public O(Ljava/lang/Object;)V
    .locals 4

    const-string v0, "result"

    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    const-string v2, "version"

    const/4 v3, 0x2

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v2, "id"

    iget-object v3, p0, LHw0;->c:Ljava/lang/Object;

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {v1, v0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    iget-object p1, p0, LHw0;->b:Ljava/lang/Object;

    check-cast p1, LQz0;

    iget-object p1, p1, LQz0;->b:Ljava/lang/Object;

    check-cast p1, LWD1;

    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "toString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, v0}, LWD1;->c(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    const-string v0, "Qz0"

    const-string v1, "Responding failed"

    invoke-static {v0, v1, p1}, Lv50;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public P(Z)V
    .locals 5

    iget-object v0, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v0, LxZ1;

    iget-object v0, v0, LxZ1;->b:Ljava/lang/Object;

    check-cast v0, LbA2;

    iget-object v0, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, Lg00;

    iget-boolean v1, v0, Lg00;->c:Z

    if-eq v1, p1, :cond_1

    iget-object v1, v0, Lg00;->b:Lf00;

    if-eqz v1, :cond_0

    invoke-static {}, LOZ;->a()LOZ;

    move-result-object v1

    iget-object v2, v0, Lg00;->b:Lf00;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v3, "initCallback cannot be null"

    invoke-static {v2, v3}, Lqh2;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, v1, LOZ;->a:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/concurrent/locks/Lock;->lock()V

    :try_start_0
    iget-object v1, v1, LOZ;->b:Lgi;

    invoke-virtual {v1, v2}, Lgi;->remove(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    throw p1

    :cond_0
    :goto_0
    iput-boolean p1, v0, Lg00;->c:Z

    if-eqz p1, :cond_1

    iget-object p1, v0, Lg00;->a:Landroid/widget/EditText;

    invoke-static {}, LOZ;->a()LOZ;

    move-result-object v0

    invoke-virtual {v0}, LOZ;->c()I

    move-result v0

    invoke-static {p1, v0}, Lg00;->a(Landroid/widget/EditText;I)V

    :cond_1
    return-void
.end method

.method public Q(Ljava/lang/String;LEw;)V
    .locals 8

    const-string v0, "service"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "encryptionResult"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, ":u"

    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lgw2;->Z(Ljava/lang/String;)LZq1;

    move-result-object v3

    const-string v0, ":p"

    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lgw2;->Z(Ljava/lang/String;)LZq1;

    move-result-object v5

    const-string v0, ":c"

    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lgw2;->Z(Ljava/lang/String;)LZq1;

    move-result-object v6

    new-instance v1, LGK;

    const/4 v7, 0x0

    move-object v2, p0

    move-object v4, p2

    invoke-direct/range {v1 .. v7}, LGK;-><init>(LHw0;LZq1;LEw;LZq1;LZq1;LyF;)V

    iget-object p1, v2, LHw0;->b:Ljava/lang/Object;

    check-cast p1, LuF;

    iget-object p1, p1, LuF;->a:LHG;

    new-instance p2, LBK;

    const/4 v0, 0x0

    invoke-direct {p2, v1, v0}, LBK;-><init>(Lkotlin/jvm/functions/Function1;LyF;)V

    invoke-static {p1, p2}, Lth0;->T(LHG;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    return-void
.end method

.method public R(Landroid/graphics/drawable/Drawable;Z)Landroid/graphics/drawable/Drawable;
    .locals 7

    instance-of v0, p1, LHv2;

    if-eqz v0, :cond_0

    move-object p2, p1

    check-cast p2, LHv2;

    check-cast p2, LIv2;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto/16 :goto_4

    :cond_0
    instance-of v0, p1, Landroid/graphics/drawable/LayerDrawable;

    const/4 v1, 0x1

    if-eqz v0, :cond_5

    check-cast p1, Landroid/graphics/drawable/LayerDrawable;

    invoke-virtual {p1}, Landroid/graphics/drawable/LayerDrawable;->getNumberOfLayers()I

    move-result p2

    new-array v0, p2, [Landroid/graphics/drawable/Drawable;

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, p2, :cond_3

    invoke-virtual {p1, v3}, Landroid/graphics/drawable/LayerDrawable;->getId(I)I

    move-result v4

    invoke-virtual {p1, v3}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v5

    const v6, 0x102000d

    if-eq v4, v6, :cond_2

    const v6, 0x102000f

    if-ne v4, v6, :cond_1

    goto :goto_1

    :cond_1
    move v4, v2

    goto :goto_2

    :cond_2
    :goto_1
    move v4, v1

    :goto_2
    invoke-virtual {p0, v5, v4}, LHw0;->R(Landroid/graphics/drawable/Drawable;Z)Landroid/graphics/drawable/Drawable;

    move-result-object v4

    aput-object v4, v0, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_3
    new-instance v1, Landroid/graphics/drawable/LayerDrawable;

    invoke-direct {v1, v0}, Landroid/graphics/drawable/LayerDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    :goto_3
    if-ge v2, p2, :cond_4

    invoke-virtual {p1, v2}, Landroid/graphics/drawable/LayerDrawable;->getId(I)I

    move-result v0

    invoke-virtual {v1, v2, v0}, Landroid/graphics/drawable/LayerDrawable;->setId(II)V

    invoke-virtual {p1, v2}, Landroid/graphics/drawable/LayerDrawable;->getLayerGravity(I)I

    move-result v0

    invoke-virtual {v1, v2, v0}, Landroid/graphics/drawable/LayerDrawable;->setLayerGravity(II)V

    invoke-virtual {p1, v2}, Landroid/graphics/drawable/LayerDrawable;->getLayerWidth(I)I

    move-result v0

    invoke-virtual {v1, v2, v0}, Landroid/graphics/drawable/LayerDrawable;->setLayerWidth(II)V

    invoke-virtual {p1, v2}, Landroid/graphics/drawable/LayerDrawable;->getLayerHeight(I)I

    move-result v0

    invoke-virtual {v1, v2, v0}, Landroid/graphics/drawable/LayerDrawable;->setLayerHeight(II)V

    invoke-virtual {p1, v2}, Landroid/graphics/drawable/LayerDrawable;->getLayerInsetLeft(I)I

    move-result v0

    invoke-virtual {v1, v2, v0}, Landroid/graphics/drawable/LayerDrawable;->setLayerInsetLeft(II)V

    invoke-virtual {p1, v2}, Landroid/graphics/drawable/LayerDrawable;->getLayerInsetRight(I)I

    move-result v0

    invoke-virtual {v1, v2, v0}, Landroid/graphics/drawable/LayerDrawable;->setLayerInsetRight(II)V

    invoke-virtual {p1, v2}, Landroid/graphics/drawable/LayerDrawable;->getLayerInsetTop(I)I

    move-result v0

    invoke-virtual {v1, v2, v0}, Landroid/graphics/drawable/LayerDrawable;->setLayerInsetTop(II)V

    invoke-virtual {p1, v2}, Landroid/graphics/drawable/LayerDrawable;->getLayerInsetBottom(I)I

    move-result v0

    invoke-virtual {v1, v2, v0}, Landroid/graphics/drawable/LayerDrawable;->setLayerInsetBottom(II)V

    invoke-virtual {p1, v2}, Landroid/graphics/drawable/LayerDrawable;->getLayerInsetStart(I)I

    move-result v0

    invoke-virtual {v1, v2, v0}, Landroid/graphics/drawable/LayerDrawable;->setLayerInsetStart(II)V

    invoke-virtual {p1, v2}, Landroid/graphics/drawable/LayerDrawable;->getLayerInsetEnd(I)I

    move-result v0

    invoke-virtual {v1, v2, v0}, Landroid/graphics/drawable/LayerDrawable;->setLayerInsetEnd(II)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_3

    :cond_4
    return-object v1

    :cond_5
    instance-of v0, p1, Landroid/graphics/drawable/BitmapDrawable;

    if-eqz v0, :cond_8

    check-cast p1, Landroid/graphics/drawable/BitmapDrawable;

    invoke-virtual {p1}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    move-result-object v0

    iget-object v2, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v2, Landroid/graphics/Bitmap;

    if-nez v2, :cond_6

    iput-object v0, p0, LHw0;->c:Ljava/lang/Object;

    :cond_6
    new-instance v2, Landroid/graphics/drawable/ShapeDrawable;

    const/16 v3, 0x8

    new-array v3, v3, [F

    fill-array-data v3, :array_0

    new-instance v4, Landroid/graphics/drawable/shapes/RoundRectShape;

    const/4 v5, 0x0

    invoke-direct {v4, v3, v5, v5}, Landroid/graphics/drawable/shapes/RoundRectShape;-><init>([FLandroid/graphics/RectF;[F)V

    invoke-direct {v2, v4}, Landroid/graphics/drawable/ShapeDrawable;-><init>(Landroid/graphics/drawable/shapes/Shape;)V

    new-instance v3, Landroid/graphics/BitmapShader;

    sget-object v4, Landroid/graphics/Shader$TileMode;->REPEAT:Landroid/graphics/Shader$TileMode;

    sget-object v5, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    invoke-direct {v3, v0, v4, v5}, Landroid/graphics/BitmapShader;-><init>(Landroid/graphics/Bitmap;Landroid/graphics/Shader$TileMode;Landroid/graphics/Shader$TileMode;)V

    invoke-virtual {v2}, Landroid/graphics/drawable/ShapeDrawable;->getPaint()Landroid/graphics/Paint;

    move-result-object v0

    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    invoke-virtual {v2}, Landroid/graphics/drawable/ShapeDrawable;->getPaint()Landroid/graphics/Paint;

    move-result-object v0

    invoke-virtual {p1}, Landroid/graphics/drawable/BitmapDrawable;->getPaint()Landroid/graphics/Paint;

    move-result-object p1

    invoke-virtual {p1}, Landroid/graphics/Paint;->getColorFilter()Landroid/graphics/ColorFilter;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    if-eqz p2, :cond_7

    new-instance p1, Landroid/graphics/drawable/ClipDrawable;

    const/4 p2, 0x3

    invoke-direct {p1, v2, p2, v1}, Landroid/graphics/drawable/ClipDrawable;-><init>(Landroid/graphics/drawable/Drawable;II)V

    return-object p1

    :cond_7
    return-object v2

    :cond_8
    :goto_4
    return-object p1

    nop

    :array_0
    .array-data 4
        0x40a00000    # 5.0f
        0x40a00000    # 5.0f
        0x40a00000    # 5.0f
        0x40a00000    # 5.0f
        0x40a00000    # 5.0f
        0x40a00000    # 5.0f
        0x40a00000    # 5.0f
        0x40a00000    # 5.0f
    .end array-data
.end method

.method public S(Lu21;)V
    .locals 1

    iget-object v0, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v0, LO31;

    invoke-virtual {v0, p1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_2

    instance-of v0, p1, LE31;

    if-eqz v0, :cond_1

    check-cast p1, LE31;

    iget-object v0, p1, LE31;->a:[Ljava/lang/Object;

    iget p1, p1, LE31;->b:I

    if-gtz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    aget-object p1, v0, p1

    const-string v0, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_1
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_2
    :goto_0
    return-void
.end method

.method public a(Landroid/net/Uri;LPJ;)LDk0;
    .locals 1

    iget-object v0, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v0, LZl1;

    invoke-interface {v0, p1, p2}, LZl1;->a(Landroid/net/Uri;LPJ;)LDk0;

    move-result-object p1

    iget-object p2, p0, LHw0;->c:Ljava/lang/Object;

    check-cast p2, Ljava/util/List;

    if-eqz p2, :cond_1

    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1, p2}, LDk0;->a(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LDk0;

    :cond_1
    :goto_0
    return-object p1
.end method

.method public b(Lp50;J)LPn;
    .locals 16

    move-object/from16 v0, p0

    invoke-interface/range {p1 .. p1}, Lp50;->getPosition()J

    move-result-wide v5

    invoke-interface/range {p1 .. p1}, Lp50;->getLength()J

    move-result-wide v1

    sub-long/2addr v1, v5

    const-wide/16 v3, 0x4e20

    invoke-static {v3, v4, v1, v2}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v1

    long-to-int v1, v1

    iget-object v2, v0, LHw0;->c:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v2, v1}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v3

    const/4 v4, 0x0

    move-object/from16 v7, p1

    invoke-interface {v7, v4, v3, v1}, Lp50;->d(I[BI)V

    const/4 v1, -0x1

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    move v7, v1

    move-wide v10, v3

    :goto_0
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v8

    const/4 v9, 0x4

    if-lt v8, v9, :cond_e

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v8

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v12

    invoke-static {v12, v8}, LC80;->H(I[B)I

    move-result v8

    const/4 v12, 0x1

    const/16 v13, 0x1ba

    if-eq v8, v13, :cond_0

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    goto :goto_0

    :cond_0
    invoke-virtual {v2, v9}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-static {v2}, Lgv1;->c(Landroidx/media3/common/util/ParsableByteArray;)J

    move-result-wide v14

    cmp-long v1, v14, v3

    if-eqz v1, :cond_4

    iget-object v1, v0, LHw0;->b:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/common/util/TimestampAdjuster;

    invoke-virtual {v1, v14, v15}, Landroidx/media3/common/util/TimestampAdjuster;->adjustTsTimestamp(J)J

    move-result-wide v14

    cmp-long v1, v14, p2

    if-lez v1, :cond_2

    cmp-long v1, v10, v3

    if-nez v1, :cond_1

    new-instance v1, LPn;

    const/4 v2, -0x1

    move-wide v3, v14

    invoke-direct/range {v1 .. v6}, LPn;-><init>(IJJ)V

    return-object v1

    :cond_1
    int-to-long v1, v7

    add-long v11, v5, v1

    new-instance v7, LPn;

    const/4 v8, 0x0

    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    invoke-direct/range {v7 .. v12}, LPn;-><init>(IJJ)V

    return-object v7

    :cond_2
    move-wide v7, v14

    const-wide/32 v10, 0x186a0

    add-long v14, v7, v10

    cmp-long v1, v14, p2

    if-lez v1, :cond_3

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v1

    int-to-long v1, v1

    add-long v11, v5, v1

    new-instance v7, LPn;

    const/4 v8, 0x0

    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    invoke-direct/range {v7 .. v12}, LPn;-><init>(IJJ)V

    return-object v7

    :cond_3
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v1

    move-wide v10, v7

    move v7, v1

    :cond_4
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v1

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v8

    const/16 v14, 0xa

    if-ge v8, v14, :cond_5

    invoke-virtual {v2, v1}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    goto/16 :goto_2

    :cond_5
    const/16 v8, 0x9

    invoke-virtual {v2, v8}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v8

    and-int/lit8 v8, v8, 0x7

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v14

    if-ge v14, v8, :cond_6

    invoke-virtual {v2, v1}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    goto/16 :goto_2

    :cond_6
    invoke-virtual {v2, v8}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v8

    if-ge v8, v9, :cond_7

    invoke-virtual {v2, v1}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    goto :goto_2

    :cond_7
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v8

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v14

    invoke-static {v14, v8}, LC80;->H(I[B)I

    move-result v8

    const/16 v14, 0x1bb

    if-ne v8, v14, :cond_9

    invoke-virtual {v2, v9}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v8

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v14

    if-ge v14, v8, :cond_8

    invoke-virtual {v2, v1}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    goto :goto_2

    :cond_8
    invoke-virtual {v2, v8}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    :cond_9
    :goto_1
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v8

    if-lt v8, v9, :cond_d

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v8

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v14

    invoke-static {v14, v8}, LC80;->H(I[B)I

    move-result v8

    if-eq v8, v13, :cond_d

    const/16 v14, 0x1b9

    if-ne v8, v14, :cond_a

    goto :goto_2

    :cond_a
    ushr-int/lit8 v8, v8, 0x8

    if-eq v8, v12, :cond_b

    goto :goto_2

    :cond_b
    invoke-virtual {v2, v9}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v8

    const/4 v14, 0x2

    if-ge v8, v14, :cond_c

    invoke-virtual {v2, v1}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    goto :goto_2

    :cond_c
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v8

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v14

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v15

    add-int/2addr v15, v8

    invoke-static {v14, v15}, Ljava/lang/Math;->min(II)I

    move-result v8

    invoke-virtual {v2, v8}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    goto :goto_1

    :cond_d
    :goto_2
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v1

    goto/16 :goto_0

    :cond_e
    cmp-long v2, v10, v3

    if-eqz v2, :cond_f

    int-to-long v1, v1

    add-long v12, v5, v1

    new-instance v8, LPn;

    const/4 v9, -0x2

    invoke-direct/range {v8 .. v13}, LPn;-><init>(IJJ)V

    return-object v8

    :cond_f
    sget-object v1, LPn;->d:LPn;

    return-object v1
.end method

.method public c(Ljava/lang/CharSequence;IILhh2;)Z
    .locals 3

    iget v0, p4, Lhh2;->c:I

    and-int/lit8 v0, v0, 0x4

    const/4 v1, 0x1

    if-lez v0, :cond_0

    return v1

    :cond_0
    iget-object v0, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v0, LJj2;

    if-nez v0, :cond_2

    new-instance v0, LJj2;

    instance-of v2, p1, Landroid/text/Spannable;

    if-eqz v2, :cond_1

    check-cast p1, Landroid/text/Spannable;

    goto :goto_0

    :cond_1
    new-instance v2, Landroid/text/SpannableString;

    invoke-direct {v2, p1}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    move-object p1, v2

    :goto_0
    invoke-direct {v0, p1}, LJj2;-><init>(Landroid/text/Spannable;)V

    iput-object v0, p0, LHw0;->b:Ljava/lang/Object;

    :cond_2
    iget-object p1, p0, LHw0;->c:Ljava/lang/Object;

    check-cast p1, LW81;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, Lih2;

    invoke-direct {p1, p4}, Lih2;-><init>(Lhh2;)V

    iget-object p4, p0, LHw0;->b:Ljava/lang/Object;

    check-cast p4, LJj2;

    const/16 v0, 0x21

    invoke-virtual {p4, p1, p2, p3, v0}, LJj2;->setSpan(Ljava/lang/Object;III)V

    return v1
.end method

.method public cancel()V
    .locals 2

    iget-object v0, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v0, Ldj;

    const/4 v1, 0x1

    invoke-virtual {v0, v1, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v0, Lrl;

    invoke-virtual {v0}, Lrl;->invoke()Ljava/lang/Object;

    :cond_0
    return-void
.end method

.method public d()V
    .locals 2

    iget-object v0, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/util/ParsableByteArray;

    sget-object v1, Landroidx/media3/common/util/Util;->EMPTY_BYTE_ARRAY:[B

    invoke-virtual {v0, v1}, Landroidx/media3/common/util/ParsableByteArray;->reset([B)V

    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    iget v0, p0, LHw0;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :pswitch_0
    instance-of v0, p1, Lil1;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    check-cast p1, Lil1;

    iget-object v0, p1, Lil1;->a:Ljava/lang/Object;

    iget-object v2, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    if-eq v0, v2, :cond_1

    if-eqz v0, :cond_3

    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    :cond_1
    iget-object p1, p1, Lil1;->b:Ljava/lang/Object;

    iget-object v0, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    if-eq p1, v0, :cond_2

    if-eqz p1, :cond_3

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    :cond_2
    const/4 v1, 0x1

    :cond_3
    :goto_0
    return v1

    :pswitch_data_0
    .packed-switch 0x18
        :pswitch_0
    .end packed-switch
.end method

.method public f(LRt1;Lq41;)LJd;
    .locals 10

    const-string v0, "proto"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "nameResolver"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p1, LRt1;->c:I

    invoke-static {p2, v0}, Lbv2;->u(Lq41;I)Lkx;

    move-result-object v0

    iget-object v1, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v1, Ls11;

    iget-object v2, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v2, LTs;

    invoke-static {v1, v0, v2}, Lqh2;->K(Ls11;Lkx;LTs;)Ldx;

    move-result-object v0

    iget-object v1, p1, LRt1;->d:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-eqz v1, :cond_7

    invoke-static {v0}, LX10;->f(LlM;)Z

    move-result v1

    if-nez v1, :cond_7

    sget v1, LGR;->a:I

    sget-object v1, Lmx;->e:Lmx;

    invoke-static {v0, v1}, LGR;->m(LlM;Lmx;)Z

    move-result v1

    if-eqz v1, :cond_7

    invoke-interface {v0}, Ldx;->d()Ljava/util/Collection;

    move-result-object v1

    const-string v2, "getConstructors(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v1}, Ltz;->k1(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LYw;

    if-eqz v1, :cond_7

    check-cast v1, LYe0;

    invoke-virtual {v1}, LYe0;->z()Ljava/util/List;

    move-result-object v1

    const-string v2, "getValueParameters(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/lang/Iterable;

    const/16 v2, 0xa

    invoke-static {v1, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-static {v2}, LgW0;->e0(I)I

    move-result v2

    const/16 v3, 0x10

    if-ge v2, v3, :cond_0

    move v2, v3

    :cond_0
    new-instance v3, Ljava/util/LinkedHashMap;

    invoke-direct {v3, v2}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v4, v2

    check-cast v4, LMl2;

    check-cast v4, LmM;

    invoke-virtual {v4}, LmM;->getName()Lo41;

    move-result-object v4

    invoke-interface {v3, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    iget-object p1, p1, LRt1;->d:Ljava/util/List;

    const-string v1, "getArgumentList(...)"

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_2
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LPt1;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget v4, v2, LPt1;->c:I

    invoke-static {p2, v4}, Lbv2;->w(Lq41;I)Lo41;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LMl2;

    const/4 v5, 0x0

    if-nez v4, :cond_3

    goto :goto_2

    :cond_3
    new-instance v6, Lkotlin/Pair;

    iget v7, v2, LPt1;->c:I

    invoke-static {p2, v7}, Lbv2;->w(Lq41;I)Lo41;

    move-result-object v7

    check-cast v4, LQl2;

    invoke-virtual {v4}, LQl2;->getType()LtI0;

    move-result-object v4

    const-string v8, "getType(...)"

    invoke-static {v4, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v2, LPt1;->d:LOt1;

    const-string v8, "getValue(...)"

    invoke-static {v2, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, v4, v2, p2}, LHw0;->N(LtI0;LOt1;Lq41;)LKD;

    move-result-object v8

    invoke-virtual {p0, v8, v4, v2}, LHw0;->x(LKD;LtI0;LOt1;)Z

    move-result v9

    if-eqz v9, :cond_4

    move-object v5, v8

    :cond_4
    if-nez v5, :cond_5

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v8, "Unexpected argument value: actual type "

    invoke-direct {v5, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, v2, LOt1;->c:LNt1;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " != expected type "

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v4, "message"

    invoke-static {v2, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v5, LY10;

    invoke-direct {v5, v2}, LY10;-><init>(Ljava/lang/String;)V

    :cond_5
    invoke-direct {v6, v7, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v5, v6

    :goto_2
    if-eqz v5, :cond_2

    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_6
    invoke-static {v1}, LfW0;->t0(Ljava/util/ArrayList;)Ljava/util/Map;

    move-result-object p1

    goto :goto_3

    :cond_7
    sget-object p1, Lt00;->a:Lt00;

    :goto_3
    new-instance p2, LJd;

    invoke-interface {v0}, Ldx;->h()LKU1;

    move-result-object v0

    sget-object v1, LIX1;->j9:Ltd1;

    invoke-direct {p2, v0, p1, v1}, LJd;-><init>(LKU1;Ljava/util/Map;LIX1;)V

    return-object p2
.end method

.method public g(Landroidx/fragment/app/o;Landroid/os/Bundle;Z)V
    .locals 3

    const-string v0, "f"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/x;

    iget-object v1, v0, Landroidx/fragment/app/x;->y:Landroidx/fragment/app/o;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/x;

    move-result-object v1

    const-string v2, "parent.getParentFragmentManager()"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v1, Landroidx/fragment/app/x;->o:LHw0;

    const/4 v2, 0x1

    invoke-virtual {v1, p1, p2, v2}, LHw0;->g(Landroidx/fragment/app/o;Landroid/os/Bundle;Z)V

    :cond_0
    iget-object v1, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ldd0;

    if-eqz p3, :cond_1

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_1
    iget-object v2, v2, Ldd0;->a:Lid0;

    invoke-virtual {v2, v0, p1, p2}, Lid0;->onFragmentActivityCreated(Landroidx/fragment/app/x;Landroidx/fragment/app/o;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_2
    return-void
.end method

.method public getResult()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v0, LJj2;

    return-object v0
.end method

.method public h(Landroidx/fragment/app/o;Z)V
    .locals 4

    const-string v0, "f"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/x;

    iget-object v1, v0, Landroidx/fragment/app/x;->w:Lcd0;

    iget-object v1, v1, Lcd0;->b:Landroidx/fragment/app/FragmentActivity;

    iget-object v2, v0, Landroidx/fragment/app/x;->y:Landroidx/fragment/app/o;

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/x;

    move-result-object v2

    const-string v3, "parent.getParentFragmentManager()"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v2, Landroidx/fragment/app/x;->o:LHw0;

    const/4 v3, 0x1

    invoke-virtual {v2, p1, v3}, LHw0;->h(Landroidx/fragment/app/o;Z)V

    :cond_0
    iget-object v2, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v2, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v2}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ldd0;

    if-eqz p2, :cond_1

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_1
    iget-object v3, v3, Ldd0;->a:Lid0;

    invoke-virtual {v3, v0, p1, v1}, Lid0;->onFragmentAttached(Landroidx/fragment/app/x;Landroidx/fragment/app/o;Landroid/content/Context;)V

    goto :goto_0

    :cond_2
    return-void
.end method

.method public hashCode()I
    .locals 3

    iget v0, p0, LHw0;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0

    :pswitch_0
    iget-object v0, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    :goto_0
    iget-object v2, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v1

    :goto_1
    xor-int/2addr v0, v1

    return v0

    :pswitch_data_0
    .packed-switch 0x18
        :pswitch_0
    .end packed-switch
.end method

.method public i(Landroidx/fragment/app/o;Landroid/os/Bundle;Z)V
    .locals 3

    const-string v0, "f"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/x;

    iget-object v1, v0, Landroidx/fragment/app/x;->y:Landroidx/fragment/app/o;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/x;

    move-result-object v1

    const-string v2, "parent.getParentFragmentManager()"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v1, Landroidx/fragment/app/x;->o:LHw0;

    const/4 v2, 0x1

    invoke-virtual {v1, p1, p2, v2}, LHw0;->i(Landroidx/fragment/app/o;Landroid/os/Bundle;Z)V

    :cond_0
    iget-object v1, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ldd0;

    if-eqz p3, :cond_1

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_1
    iget-object v2, v2, Ldd0;->a:Lid0;

    invoke-virtual {v2, v0, p1, p2}, Lid0;->onFragmentCreated(Landroidx/fragment/app/x;Landroidx/fragment/app/o;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_2
    return-void
.end method

.method public j(Landroidx/fragment/app/o;Z)V
    .locals 3

    const-string v0, "f"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/x;

    iget-object v1, v0, Landroidx/fragment/app/x;->y:Landroidx/fragment/app/o;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/x;

    move-result-object v1

    const-string v2, "parent.getParentFragmentManager()"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v1, Landroidx/fragment/app/x;->o:LHw0;

    const/4 v2, 0x1

    invoke-virtual {v1, p1, v2}, LHw0;->j(Landroidx/fragment/app/o;Z)V

    :cond_0
    iget-object v1, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ldd0;

    if-eqz p2, :cond_1

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_1
    iget-object v2, v2, Ldd0;->a:Lid0;

    invoke-virtual {v2, v0, p1}, Lid0;->onFragmentDestroyed(Landroidx/fragment/app/x;Landroidx/fragment/app/o;)V

    goto :goto_0

    :cond_2
    return-void
.end method

.method public k(Landroidx/fragment/app/o;Z)V
    .locals 3

    const-string v0, "f"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/x;

    iget-object v1, v0, Landroidx/fragment/app/x;->y:Landroidx/fragment/app/o;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/x;

    move-result-object v1

    const-string v2, "parent.getParentFragmentManager()"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v1, Landroidx/fragment/app/x;->o:LHw0;

    const/4 v2, 0x1

    invoke-virtual {v1, p1, v2}, LHw0;->k(Landroidx/fragment/app/o;Z)V

    :cond_0
    iget-object v1, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ldd0;

    if-eqz p2, :cond_1

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_1
    iget-object v2, v2, Ldd0;->a:Lid0;

    invoke-virtual {v2, v0, p1}, Lid0;->onFragmentDetached(Landroidx/fragment/app/x;Landroidx/fragment/app/o;)V

    goto :goto_0

    :cond_2
    return-void
.end method

.method public l(Landroidx/fragment/app/o;Z)V
    .locals 3

    const-string v0, "f"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/x;

    iget-object v1, v0, Landroidx/fragment/app/x;->y:Landroidx/fragment/app/o;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/x;

    move-result-object v1

    const-string v2, "parent.getParentFragmentManager()"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v1, Landroidx/fragment/app/x;->o:LHw0;

    const/4 v2, 0x1

    invoke-virtual {v1, p1, v2}, LHw0;->l(Landroidx/fragment/app/o;Z)V

    :cond_0
    iget-object v1, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ldd0;

    if-eqz p2, :cond_1

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_1
    iget-object v2, v2, Ldd0;->a:Lid0;

    invoke-virtual {v2, v0, p1}, Lid0;->onFragmentPaused(Landroidx/fragment/app/x;Landroidx/fragment/app/o;)V

    goto :goto_0

    :cond_2
    return-void
.end method

.method public m(Ljava/lang/Object;Ljava/io/File;LBg1;)Z
    .locals 3

    check-cast p1, LJH1;

    iget-object v0, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v0, Lvo;

    new-instance v1, LKo;

    invoke-interface {p1}, LJH1;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/graphics/drawable/BitmapDrawable;

    invoke-virtual {p1}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    move-result-object p1

    iget-object v2, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v2, LJo;

    invoke-direct {v1, v2, p1}, LKo;-><init>(LJo;Landroid/graphics/Bitmap;)V

    invoke-virtual {v0, v1, p2, p3}, Lvo;->m(Ljava/lang/Object;Ljava/io/File;LBg1;)Z

    move-result p1

    return p1
.end method

.method public n(Landroidx/fragment/app/o;Z)V
    .locals 4

    const-string v0, "f"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/x;

    iget-object v1, v0, Landroidx/fragment/app/x;->w:Lcd0;

    iget-object v1, v1, Lcd0;->b:Landroidx/fragment/app/FragmentActivity;

    iget-object v2, v0, Landroidx/fragment/app/x;->y:Landroidx/fragment/app/o;

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/x;

    move-result-object v2

    const-string v3, "parent.getParentFragmentManager()"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v2, Landroidx/fragment/app/x;->o:LHw0;

    const/4 v3, 0x1

    invoke-virtual {v2, p1, v3}, LHw0;->n(Landroidx/fragment/app/o;Z)V

    :cond_0
    iget-object v2, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v2, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v2}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ldd0;

    if-eqz p2, :cond_1

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_1
    iget-object v3, v3, Ldd0;->a:Lid0;

    invoke-virtual {v3, v0, p1, v1}, Lid0;->onFragmentPreAttached(Landroidx/fragment/app/x;Landroidx/fragment/app/o;Landroid/content/Context;)V

    goto :goto_0

    :cond_2
    return-void
.end method

.method public o(Ljava/lang/UnsatisfiedLinkError;[LtX1;)Z
    .locals 2

    iget-object p2, p0, LHw0;->b:Ljava/lang/Object;

    check-cast p2, Landroid/content/Context;

    invoke-virtual {p2}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object p2

    iget-object p2, p2, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    new-instance v0, Ljava/io/File;

    invoke-direct {v0, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "Base apk exists: "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "soloader.recovery.CheckBaseApkExists"

    invoke-static {p2, p1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    const/4 p1, 0x0

    return p1

    :cond_0
    const-string v0, "Base apk does not exist: "

    const-string v1, ". "

    invoke-static {v0, p2, v1}, LLz;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    iget-object v0, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v0, Ldm;

    invoke-virtual {v0, p2}, Ldm;->F(Ljava/lang/StringBuilder;)V

    new-instance v0, Lcom/facebook/soloader/NoBaseApkException;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {v0, p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method

.method public p(LBg1;)I
    .locals 0

    const/4 p1, 0x2

    return p1
.end method

.method public q(Landroidx/fragment/app/o;Landroid/os/Bundle;Z)V
    .locals 3

    const-string v0, "f"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/x;

    iget-object v1, v0, Landroidx/fragment/app/x;->y:Landroidx/fragment/app/o;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/x;

    move-result-object v1

    const-string v2, "parent.getParentFragmentManager()"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v1, Landroidx/fragment/app/x;->o:LHw0;

    const/4 v2, 0x1

    invoke-virtual {v1, p1, p2, v2}, LHw0;->q(Landroidx/fragment/app/o;Landroid/os/Bundle;Z)V

    :cond_0
    iget-object v1, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ldd0;

    if-eqz p3, :cond_1

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_1
    iget-object v2, v2, Ldd0;->a:Lid0;

    invoke-virtual {v2, v0, p1, p2}, Lid0;->onFragmentPreCreated(Landroidx/fragment/app/x;Landroidx/fragment/app/o;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_2
    return-void
.end method

.method public r(Landroidx/fragment/app/o;Z)V
    .locals 3

    const-string v0, "f"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/x;

    iget-object v1, v0, Landroidx/fragment/app/x;->y:Landroidx/fragment/app/o;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/x;

    move-result-object v1

    const-string v2, "parent.getParentFragmentManager()"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v1, Landroidx/fragment/app/x;->o:LHw0;

    const/4 v2, 0x1

    invoke-virtual {v1, p1, v2}, LHw0;->r(Landroidx/fragment/app/o;Z)V

    :cond_0
    iget-object v1, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ldd0;

    if-eqz p2, :cond_1

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_1
    iget-object v2, v2, Ldd0;->a:Lid0;

    invoke-virtual {v2, v0, p1}, Lid0;->onFragmentResumed(Landroidx/fragment/app/x;Landroidx/fragment/app/o;)V

    goto :goto_0

    :cond_2
    return-void
.end method

.method public s(Landroidx/fragment/app/o;Landroid/os/Bundle;Z)V
    .locals 3

    const-string v0, "f"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/x;

    iget-object v1, v0, Landroidx/fragment/app/x;->y:Landroidx/fragment/app/o;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/x;

    move-result-object v1

    const-string v2, "parent.getParentFragmentManager()"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v1, Landroidx/fragment/app/x;->o:LHw0;

    const/4 v2, 0x1

    invoke-virtual {v1, p1, p2, v2}, LHw0;->s(Landroidx/fragment/app/o;Landroid/os/Bundle;Z)V

    :cond_0
    iget-object v1, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ldd0;

    if-eqz p3, :cond_1

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_1
    iget-object v2, v2, Ldd0;->a:Lid0;

    invoke-virtual {v2, v0, p1, p2}, Lid0;->onFragmentSaveInstanceState(Landroidx/fragment/app/x;Landroidx/fragment/app/o;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_2
    return-void
.end method

.method public t(Landroidx/fragment/app/o;Z)V
    .locals 3

    const-string v0, "f"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/x;

    iget-object v1, v0, Landroidx/fragment/app/x;->y:Landroidx/fragment/app/o;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/x;

    move-result-object v1

    const-string v2, "parent.getParentFragmentManager()"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v1, Landroidx/fragment/app/x;->o:LHw0;

    const/4 v2, 0x1

    invoke-virtual {v1, p1, v2}, LHw0;->t(Landroidx/fragment/app/o;Z)V

    :cond_0
    iget-object v1, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ldd0;

    if-eqz p2, :cond_1

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_1
    iget-object v2, v2, Ldd0;->a:Lid0;

    invoke-virtual {v2, v0, p1}, Lid0;->onFragmentStarted(Landroidx/fragment/app/x;Landroidx/fragment/app/o;)V

    goto :goto_0

    :cond_2
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    iget v0, p0, LHw0;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Pair{"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "}"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x18
        :pswitch_0
    .end packed-switch
.end method

.method public u(Landroidx/fragment/app/o;Z)V
    .locals 3

    const-string v0, "f"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/x;

    iget-object v1, v0, Landroidx/fragment/app/x;->y:Landroidx/fragment/app/o;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/x;

    move-result-object v1

    const-string v2, "parent.getParentFragmentManager()"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v1, Landroidx/fragment/app/x;->o:LHw0;

    const/4 v2, 0x1

    invoke-virtual {v1, p1, v2}, LHw0;->u(Landroidx/fragment/app/o;Z)V

    :cond_0
    iget-object v1, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ldd0;

    if-eqz p2, :cond_1

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_1
    iget-object v2, v2, Ldd0;->a:Lid0;

    invoke-virtual {v2, v0, p1}, Lid0;->onFragmentStopped(Landroidx/fragment/app/x;Landroidx/fragment/app/o;)V

    goto :goto_0

    :cond_2
    return-void
.end method

.method public v(Landroidx/fragment/app/o;Landroid/view/View;Landroid/os/Bundle;Z)V
    .locals 3

    const-string v0, "f"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "v"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/x;

    iget-object v1, v0, Landroidx/fragment/app/x;->y:Landroidx/fragment/app/o;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/x;

    move-result-object v1

    const-string v2, "parent.getParentFragmentManager()"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v1, Landroidx/fragment/app/x;->o:LHw0;

    const/4 v2, 0x1

    invoke-virtual {v1, p1, p2, p3, v2}, LHw0;->v(Landroidx/fragment/app/o;Landroid/view/View;Landroid/os/Bundle;Z)V

    :cond_0
    iget-object v1, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ldd0;

    if-eqz p4, :cond_1

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_1
    iget-object v2, v2, Ldd0;->a:Lid0;

    invoke-virtual {v2, v0, p1, p2, p3}, Lid0;->onFragmentViewCreated(Landroidx/fragment/app/x;Landroidx/fragment/app/o;Landroid/view/View;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_2
    return-void
.end method

.method public w(Landroidx/fragment/app/o;Z)V
    .locals 3

    const-string v0, "f"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/x;

    iget-object v1, v0, Landroidx/fragment/app/x;->y:Landroidx/fragment/app/o;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/x;

    move-result-object v1

    const-string v2, "parent.getParentFragmentManager()"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v1, Landroidx/fragment/app/x;->o:LHw0;

    const/4 v2, 0x1

    invoke-virtual {v1, p1, v2}, LHw0;->w(Landroidx/fragment/app/o;Z)V

    :cond_0
    iget-object v1, p0, LHw0;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ldd0;

    if-eqz p2, :cond_1

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_1
    iget-object v2, v2, Ldd0;->a:Lid0;

    invoke-virtual {v2, v0, p1}, Lid0;->onFragmentViewDestroyed(Landroidx/fragment/app/x;Landroidx/fragment/app/o;)V

    goto :goto_0

    :cond_2
    return-void
.end method

.method public x(LKD;LtI0;LOt1;)Z
    .locals 6

    iget-object v0, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v0, Ls11;

    iget-object v1, p3, LOt1;->c:LNt1;

    if-nez v1, :cond_0

    const/4 v1, -0x1

    goto :goto_0

    :cond_0
    sget-object v2, LKd;->a:[I

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v1, v2, v1

    :goto_0
    const/16 v2, 0xa

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eq v1, v2, :cond_6

    const/16 v2, 0xd

    if-eq v1, v2, :cond_1

    invoke-virtual {p1, v0}, LKD;->a(Ls11;)LtI0;

    move-result-object p1

    invoke-static {p1, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_1
    instance-of v1, p1, Lki;

    if-eqz v1, :cond_5

    move-object v1, p1

    check-cast v1, Lki;

    iget-object v2, v1, LKD;->a:Ljava/lang/Object;

    check-cast v2, Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    iget-object v5, p3, LOt1;->k:Ljava/util/List;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    if-ne v2, v5, :cond_5

    invoke-interface {v0}, Ls11;->e()LhI0;

    move-result-object p1

    invoke-virtual {p1, p2}, LhI0;->g(LtI0;)LtI0;

    move-result-object p1

    if-nez p1, :cond_2

    goto/16 :goto_2

    :cond_2
    iget-object p2, v1, LKD;->a:Ljava/lang/Object;

    check-cast p2, Ljava/util/Collection;

    const-string v0, "<this>"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LBx0;

    invoke-interface {p2}, Ljava/util/Collection;->size()I

    move-result p2

    sub-int/2addr p2, v3

    invoke-direct {v0, v4, p2, v3}, Lzx0;-><init>(III)V

    instance-of p2, v0, Ljava/util/Collection;

    if-eqz p2, :cond_3

    move-object p2, v0

    check-cast p2, Ljava/util/Collection;

    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    move-result p2

    if-eqz p2, :cond_3

    goto :goto_3

    :cond_3
    invoke-virtual {v0}, Lzx0;->a()LAx0;

    move-result-object p2

    :cond_4
    iget-boolean v0, p2, LAx0;->c:Z

    if-eqz v0, :cond_9

    invoke-virtual {p2}, LAx0;->nextInt()I

    move-result v0

    iget-object v2, v1, LKD;->a:Ljava/lang/Object;

    check-cast v2, Ljava/util/List;

    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LKD;

    iget-object v5, p3, LOt1;->k:Ljava/util/List;

    invoke-interface {v5, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LOt1;

    const-string v5, "getArrayElement(...)"

    invoke-static {v0, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, v2, p1, v0}, LHw0;->x(LKD;LtI0;LOt1;)Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_2

    :cond_5
    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Deserialized ArrayValue should have the same number of elements as the original array value: "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_6
    invoke-virtual {p2}, LtI0;->r0()Lig2;

    move-result-object p1

    invoke-interface {p1}, Lig2;->c()Lzx;

    move-result-object p1

    instance-of p2, p1, Ldx;

    if-eqz p2, :cond_7

    check-cast p1, Ldx;

    goto :goto_1

    :cond_7
    const/4 p1, 0x0

    :goto_1
    if-eqz p1, :cond_9

    sget-object p2, LhI0;->e:Lo41;

    sget-object p2, LFZ1;->Q:LSc0;

    invoke-static {p1, p2}, LhI0;->b(Ldx;LSc0;)Z

    move-result p1

    if-eqz p1, :cond_8

    goto :goto_3

    :cond_8
    :goto_2
    return v4

    :cond_9
    :goto_3
    return v3
.end method

.method public y(Ljava/lang/String;)V
    .locals 4

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    const-string v2, "version"

    const/4 v3, 0x2

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v2, "id"

    iget-object v3, p0, LHw0;->c:Ljava/lang/Object;

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {v1, v0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    iget-object p1, p0, LHw0;->b:Ljava/lang/Object;

    check-cast p1, LQz0;

    iget-object p1, p1, LQz0;->b:Ljava/lang/Object;

    check-cast p1, LWD1;

    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "toString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, v0}, LWD1;->c(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    const-string v0, "Qz0"

    const-string v1, "Responding with error failed"

    invoke-static {v0, v1, p1}, Lv50;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public z(Lcom/facebook/react/bridge/ReactApplicationContext;)LE11;
    .locals 6

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    new-instance v1, LtB1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iput-object v2, v1, LtB1;->a:Ljava/util/ArrayList;

    iget-object v2, p0, LHw0;->b:Ljava/lang/Object;

    check-cast v2, Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_0
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LTj1;

    invoke-interface {v4, p1}, LTj1;->e(Landroid/content/Context;)Ljava/util/List;

    move-result-object v5

    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    instance-of v5, v4, LmB1;

    if-eqz v5, :cond_0

    check-cast v4, LmB1;

    iget-object v5, v1, LtB1;->a:Ljava/util/ArrayList;

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance p1, LE11;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LTj1;

    invoke-interface {v3}, LTj1;->b()V

    sget-object v3, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    goto :goto_1

    :cond_2
    invoke-direct {p1, v1, v0}, LE11;-><init>(Ljava/util/List;Ljava/util/ArrayList;)V

    return-object p1
.end method
