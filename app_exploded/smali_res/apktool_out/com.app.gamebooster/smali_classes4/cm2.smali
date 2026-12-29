.class public abstract Lcm2;
.super Lbm2;
.source "SourceFile"


# instance fields
.field public a:[LLm1;

.field public b:Ljava/lang/String;

.field public c:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcm2;->a:[LLm1;

    const/4 v0, 0x0

    .line 3
    iput v0, p0, Lcm2;->c:I

    return-void
.end method

.method public constructor <init>(Lcm2;)V
    .locals 1

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcm2;->a:[LLm1;

    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lcm2;->c:I

    .line 7
    iget-object v0, p1, Lcm2;->b:Ljava/lang/String;

    iput-object v0, p0, Lcm2;->b:Ljava/lang/String;

    .line 8
    iget-object p1, p1, Lcm2;->a:[LLm1;

    invoke-static {p1}, LeM;->z([LLm1;)[LLm1;

    move-result-object p1

    iput-object p1, p0, Lcm2;->a:[LLm1;

    return-void
.end method


# virtual methods
.method public getPathData()[LLm1;
    .locals 1

    iget-object v0, p0, Lcm2;->a:[LLm1;

    return-object v0
.end method

.method public getPathName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcm2;->b:Ljava/lang/String;

    return-object v0
.end method

.method public setPathData([LLm1;)V
    .locals 6

    iget-object v0, p0, Lcm2;->a:[LLm1;

    invoke-static {v0, p1}, LeM;->k([LLm1;[LLm1;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p1}, LeM;->z([LLm1;)[LLm1;

    move-result-object p1

    iput-object p1, p0, Lcm2;->a:[LLm1;

    return-void

    :cond_0
    iget-object v0, p0, Lcm2;->a:[LLm1;

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    array-length v3, p1

    if-ge v2, v3, :cond_2

    aget-object v3, v0, v2

    aget-object v4, p1, v2

    iget-char v4, v4, LLm1;->a:C

    iput-char v4, v3, LLm1;->a:C

    move v3, v1

    :goto_1
    aget-object v4, p1, v2

    iget-object v4, v4, LLm1;->b:[F

    array-length v5, v4

    if-ge v3, v5, :cond_1

    aget-object v5, v0, v2

    iget-object v5, v5, LLm1;->b:[F

    aget v4, v4, v3

    aput v4, v5, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method
