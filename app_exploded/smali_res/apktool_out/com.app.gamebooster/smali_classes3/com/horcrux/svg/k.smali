.class public final Lcom/horcrux/svg/k;
.super LAQ;
.source "SourceFile"


# static fields
.field public static final h:[F


# instance fields
.field public a:LCK1;

.field public b:LCK1;

.field public c:LCK1;

.field public d:LCK1;

.field public e:Lcom/facebook/react/bridge/ReadableArray;

.field public f:I

.field public g:Landroid/graphics/Matrix;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/16 v0, 0x9

    new-array v0, v0, [F

    fill-array-data v0, :array_0

    sput-object v0, Lcom/horcrux/svg/k;->h:[F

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

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/horcrux/svg/k;->a:LCK1;

    iget-object v1, p0, Lcom/horcrux/svg/k;->b:LCK1;

    iget-object v2, p0, Lcom/horcrux/svg/k;->c:LCK1;

    iget-object v3, p0, Lcom/horcrux/svg/k;->d:LCK1;

    filled-new-array {v0, v1, v2, v3}, [LCK1;

    move-result-object v0

    new-instance v1, LQq;

    const/4 v2, 0x1

    iget v3, p0, Lcom/horcrux/svg/k;->f:I

    invoke-direct {v1, v2, v0, v3}, LQq;-><init>(I[LCK1;I)V

    iget-object v0, p0, Lcom/horcrux/svg/k;->e:Lcom/facebook/react/bridge/ReadableArray;

    iput-object v0, v1, LQq;->c:Lcom/facebook/react/bridge/ReadableArray;

    iget-object v0, p0, Lcom/horcrux/svg/k;->g:Landroid/graphics/Matrix;

    if-eqz v0, :cond_0

    iput-object v0, v1, LQq;->f:Landroid/graphics/Matrix;

    :cond_0
    invoke-virtual {p0}, Lcom/horcrux/svg/VirtualView;->getSvgView()Lcom/horcrux/svg/SvgView;

    move-result-object v0

    iget v2, p0, Lcom/horcrux/svg/k;->f:I

    const/4 v3, 0x2

    if-ne v2, v3, :cond_1

    invoke-virtual {v0}, Lcom/horcrux/svg/SvgView;->getCanvasBounds()Landroid/graphics/Rect;

    move-result-object v2

    iput-object v2, v1, LQq;->g:Landroid/graphics/Rect;

    :cond_1
    iget-object v2, p0, Lcom/horcrux/svg/VirtualView;->mName:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lcom/horcrux/svg/SvgView;->defineBrush(LQq;Ljava/lang/String;)V

    :cond_2
    return-void
.end method
