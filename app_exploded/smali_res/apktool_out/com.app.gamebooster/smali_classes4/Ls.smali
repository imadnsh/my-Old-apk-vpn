.class public final LLs;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lvm;


# static fields
.field public static final c:LLs;


# instance fields
.field public a:F

.field public final b:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LLs;

    new-instance v1, LNs;

    const/high16 v2, -0x80000000

    const/4 v3, 0x0

    invoke-direct {v1, v2, v3}, LNs;-><init>(IZ)V

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LLs;-><init>(LNs;F)V

    sput-object v0, LLs;->c:LLs;

    return-void
.end method

.method public constructor <init>(LNs;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LLs;->b:Ljava/lang/Object;

    .line 3
    iput p2, p0, LLs;->a:F

    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 1

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/high16 v0, -0x40800000    # -1.0f

    .line 5
    iput v0, p0, LLs;->a:F

    const/4 v0, 0x0

    .line 6
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LRG0;

    iput-object p1, p0, LLs;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public e(F)Z
    .locals 1

    iget v0, p0, LLs;->a:F

    cmpl-float v0, v0, p1

    if-nez v0, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    iput p1, p0, LLs;->a:F

    const/4 p1, 0x0

    return p1
.end method

.method public f()LRG0;
    .locals 1

    iget-object v0, p0, LLs;->b:Ljava/lang/Object;

    check-cast v0, LRG0;

    return-object v0
.end method

.method public h(F)Z
    .locals 0

    iget-object p1, p0, LLs;->b:Ljava/lang/Object;

    check-cast p1, LRG0;

    invoke-virtual {p1}, LRG0;->c()Z

    move-result p1

    xor-int/lit8 p1, p1, 0x1

    return p1
.end method

.method public isEmpty()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public l()F
    .locals 1

    iget-object v0, p0, LLs;->b:Ljava/lang/Object;

    check-cast v0, LRG0;

    invoke-virtual {v0}, LRG0;->b()F

    move-result v0

    return v0
.end method

.method public r()F
    .locals 1

    iget-object v0, p0, LLs;->b:Ljava/lang/Object;

    check-cast v0, LRG0;

    invoke-virtual {v0}, LRG0;->a()F

    move-result v0

    return v0
.end method
