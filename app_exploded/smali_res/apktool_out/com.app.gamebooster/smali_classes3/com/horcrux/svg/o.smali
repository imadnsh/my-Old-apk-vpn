.class public final Lcom/horcrux/svg/o;
.super LAQ;
.source "SourceFile"


# static fields
.field public static final j:[F


# instance fields
.field public a:LCK1;

.field public b:LCK1;

.field public c:LCK1;

.field public d:LCK1;

.field public e:LCK1;

.field public f:LCK1;

.field public g:Lcom/facebook/react/bridge/ReadableArray;

.field public h:I

.field public i:Landroid/graphics/Matrix;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/16 v0, 0x9

    new-array v0, v0, [F

    fill-array-data v0, :array_0

    sput-object v0, Lcom/horcrux/svg/o;->j:[F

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
    .locals 7

    iget-object v0, p0, Lcom/horcrux/svg/VirtualView;->mName:Ljava/lang/String;

    if-eqz v0, :cond_2

    iget-object v1, p0, Lcom/horcrux/svg/o;->a:LCK1;

    iget-object v2, p0, Lcom/horcrux/svg/o;->b:LCK1;

    iget-object v3, p0, Lcom/horcrux/svg/o;->c:LCK1;

    iget-object v4, p0, Lcom/horcrux/svg/o;->d:LCK1;

    iget-object v5, p0, Lcom/horcrux/svg/o;->e:LCK1;

    iget-object v6, p0, Lcom/horcrux/svg/o;->f:LCK1;

    filled-new-array/range {v1 .. v6}, [LCK1;

    move-result-object v0

    new-instance v1, LQq;

    iget v2, p0, Lcom/horcrux/svg/o;->h:I

    const/4 v3, 0x2

    invoke-direct {v1, v3, v0, v2}, LQq;-><init>(I[LCK1;I)V

    iget-object v0, p0, Lcom/horcrux/svg/o;->g:Lcom/facebook/react/bridge/ReadableArray;

    iput-object v0, v1, LQq;->c:Lcom/facebook/react/bridge/ReadableArray;

    iget-object v0, p0, Lcom/horcrux/svg/o;->i:Landroid/graphics/Matrix;

    if-eqz v0, :cond_0

    iput-object v0, v1, LQq;->f:Landroid/graphics/Matrix;

    :cond_0
    invoke-virtual {p0}, Lcom/horcrux/svg/VirtualView;->getSvgView()Lcom/horcrux/svg/SvgView;

    move-result-object v0

    iget v2, p0, Lcom/horcrux/svg/o;->h:I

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
