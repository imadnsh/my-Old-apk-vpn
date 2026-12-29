.class public final Lcom/horcrux/svg/n;
.super Lcom/horcrux/svg/g;
.source "SourceFile"


# static fields
.field public static final s:[F


# instance fields
.field public f:LCK1;

.field public g:LCK1;

.field public h:LCK1;

.field public i:LCK1;

.field public j:I

.field public k:I

.field public l:F

.field public m:F

.field public n:F

.field public o:F

.field public p:Ljava/lang/String;

.field public q:I

.field public r:Landroid/graphics/Matrix;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/16 v0, 0x9

    new-array v0, v0, [F

    fill-array-data v0, :array_0

    sput-object v0, Lcom/horcrux/svg/n;->s:[F

    return-void

    :array_0
    .array-data 4
        0x3f800000    # 1.0f
        0x0
        0x0
        0x0
        0x3f800000    # 1.0f
        0x0
        0x0
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method


# virtual methods
.method public final saveDefinition()V
    .locals 4

    iget-object v0, p0, Lcom/horcrux/svg/VirtualView;->mName:Ljava/lang/String;

    if-eqz v0, :cond_4

    iget-object v0, p0, Lcom/horcrux/svg/n;->f:LCK1;

    iget-object v1, p0, Lcom/horcrux/svg/n;->g:LCK1;

    iget-object v2, p0, Lcom/horcrux/svg/n;->h:LCK1;

    iget-object v3, p0, Lcom/horcrux/svg/n;->i:LCK1;

    filled-new-array {v0, v1, v2, v3}, [LCK1;

    move-result-object v0

    new-instance v1, LQq;

    const/4 v2, 0x3

    iget v3, p0, Lcom/horcrux/svg/n;->j:I

    invoke-direct {v1, v2, v0, v3}, LQq;-><init>(I[LCK1;I)V

    iget v0, p0, Lcom/horcrux/svg/n;->k:I

    const/4 v2, 0x1

    if-ne v0, v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    iput-boolean v2, v1, LQq;->e:Z

    iput-object p0, v1, LQq;->h:Lcom/horcrux/svg/n;

    iget-object v0, p0, Lcom/horcrux/svg/n;->r:Landroid/graphics/Matrix;

    if-eqz v0, :cond_1

    iput-object v0, v1, LQq;->f:Landroid/graphics/Matrix;

    :cond_1
    invoke-virtual {p0}, Lcom/horcrux/svg/VirtualView;->getSvgView()Lcom/horcrux/svg/SvgView;

    move-result-object v0

    iget v2, p0, Lcom/horcrux/svg/n;->j:I

    const/4 v3, 0x2

    if-eq v2, v3, :cond_2

    iget v2, p0, Lcom/horcrux/svg/n;->k:I

    if-ne v2, v3, :cond_3

    :cond_2
    invoke-virtual {v0}, Lcom/horcrux/svg/SvgView;->getCanvasBounds()Landroid/graphics/Rect;

    move-result-object v2

    iput-object v2, v1, LQq;->g:Landroid/graphics/Rect;

    :cond_3
    iget-object v2, p0, Lcom/horcrux/svg/VirtualView;->mName:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lcom/horcrux/svg/SvgView;->defineBrush(LQq;Ljava/lang/String;)V

    :cond_4
    return-void
.end method
