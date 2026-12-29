.class public final LOX1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final e:[I


# instance fields
.field public final a:F

.field public final b:[F

.field public c:I

.field public d:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/16 v0, 0xc

    new-array v0, v0, [I

    fill-array-data v0, :array_0

    sput-object v0, LOX1;->e:[I

    return-void

    :array_0
    .array-data 4
        0x1
        0x2
        0x4
        0x8
        0x10
        0x20
        0x40
        0x80
        0x100
        0x200
        0x400
        0x800
    .end array-data
.end method

.method public constructor <init>(F)V
    .locals 1

    const/16 v0, 0xc

    .line 2
    new-array v0, v0, [F

    fill-array-data v0, :array_0

    .line 3
    invoke-direct {p0, v0, p1}, LOX1;-><init>([FF)V

    return-void

    nop

    :array_0
    .array-data 4
        0x7fc00000    # Float.NaN
        0x7fc00000    # Float.NaN
        0x7fc00000    # Float.NaN
        0x7fc00000    # Float.NaN
        0x7fc00000    # Float.NaN
        0x7fc00000    # Float.NaN
        0x7fc00000    # Float.NaN
        0x7fc00000    # Float.NaN
        0x7fc00000    # Float.NaN
        0x7fc00000    # Float.NaN
        0x7fc00000    # Float.NaN
        0x7fc00000    # Float.NaN
    .end array-data
.end method

.method public constructor <init>([FF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p2, p0, LOX1;->a:F

    iput-object p1, p0, LOX1;->b:[F

    return-void
.end method


# virtual methods
.method public final a(I)F
    .locals 5

    const/4 v0, 0x4

    if-eq p1, v0, :cond_0

    const/4 v0, 0x5

    if-eq p1, v0, :cond_0

    packed-switch p1, :pswitch_data_0

    iget v0, p0, LOX1;->a:F

    goto :goto_0

    :cond_0
    :pswitch_0
    const/high16 v0, 0x7fc00000    # Float.NaN

    :goto_0
    iget v1, p0, LOX1;->c:I

    if-nez v1, :cond_1

    goto :goto_2

    :cond_1
    sget-object v2, LOX1;->e:[I

    aget v3, v2, p1

    and-int/2addr v3, v1

    iget-object v4, p0, LOX1;->b:[F

    if-eqz v3, :cond_2

    aget p1, v4, p1

    return p1

    :cond_2
    iget-boolean v3, p0, LOX1;->d:Z

    if-eqz v3, :cond_5

    const/4 v3, 0x1

    if-eq p1, v3, :cond_3

    const/4 v3, 0x3

    if-eq p1, v3, :cond_3

    const/4 p1, 0x6

    goto :goto_1

    :cond_3
    const/4 p1, 0x7

    :goto_1
    aget v3, v2, p1

    and-int/2addr v3, v1

    if-eqz v3, :cond_4

    aget p1, v4, p1

    return p1

    :cond_4
    const/16 p1, 0x8

    aget v2, v2, p1

    and-int/2addr v1, v2

    if-eqz v1, :cond_5

    aget p1, v4, p1

    return p1

    :cond_5
    :goto_2
    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x9
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final b(FI)V
    .locals 2

    iget-object v0, p0, LOX1;->b:[F

    aget v1, v0, p2

    invoke-static {v1, p1}, LLV1;->u(FF)Z

    move-result v1

    if-nez v1, :cond_3

    aput p1, v0, p2

    invoke-static {p1}, Lbp2;->c(F)Z

    move-result p1

    sget-object v0, LOX1;->e:[I

    if-eqz p1, :cond_0

    iget p1, p0, LOX1;->c:I

    aget p2, v0, p2

    not-int p2, p2

    and-int/2addr p1, p2

    goto :goto_0

    :cond_0
    iget p1, p0, LOX1;->c:I

    aget p2, v0, p2

    or-int/2addr p1, p2

    :goto_0
    iput p1, p0, LOX1;->c:I

    const/16 p2, 0x8

    aget p2, v0, p2

    and-int/2addr p2, p1

    if-nez p2, :cond_2

    const/4 p2, 0x7

    aget p2, v0, p2

    and-int/2addr p2, p1

    if-nez p2, :cond_2

    const/4 p2, 0x6

    aget p2, v0, p2

    and-int/2addr p2, p1

    if-nez p2, :cond_2

    const/16 p2, 0x9

    aget p2, v0, p2

    and-int/2addr p1, p2

    if-eqz p1, :cond_1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    goto :goto_2

    :cond_2
    :goto_1
    const/4 p1, 0x1

    :goto_2
    iput-boolean p1, p0, LOX1;->d:Z

    :cond_3
    return-void
.end method
