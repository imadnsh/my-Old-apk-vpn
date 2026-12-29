.class public LPW0;
.super Landroid/graphics/drawable/Drawable$ConstantState;
.source "SourceFile"


# instance fields
.field public a:LBS1;

.field public b:LpZ;

.field public c:Landroid/content/res/ColorStateList;

.field public d:Landroid/content/res/ColorStateList;

.field public e:Landroid/content/res/ColorStateList;

.field public f:Landroid/graphics/PorterDuff$Mode;

.field public g:Landroid/graphics/Rect;

.field public final h:F

.field public i:F

.field public j:F

.field public k:I

.field public l:F

.field public m:F

.field public n:I

.field public o:I

.field public final p:Landroid/graphics/Paint$Style;


# direct methods
.method public constructor <init>(LBS1;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable$ConstantState;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LPW0;->c:Landroid/content/res/ColorStateList;

    .line 3
    iput-object v0, p0, LPW0;->d:Landroid/content/res/ColorStateList;

    .line 4
    iput-object v0, p0, LPW0;->e:Landroid/content/res/ColorStateList;

    .line 5
    sget-object v1, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    iput-object v1, p0, LPW0;->f:Landroid/graphics/PorterDuff$Mode;

    .line 6
    iput-object v0, p0, LPW0;->g:Landroid/graphics/Rect;

    const/high16 v1, 0x3f800000    # 1.0f

    .line 7
    iput v1, p0, LPW0;->h:F

    .line 8
    iput v1, p0, LPW0;->i:F

    const/16 v1, 0xff

    .line 9
    iput v1, p0, LPW0;->k:I

    const/4 v1, 0x0

    .line 10
    iput v1, p0, LPW0;->l:F

    .line 11
    iput v1, p0, LPW0;->m:F

    const/4 v1, 0x0

    .line 12
    iput v1, p0, LPW0;->n:I

    .line 13
    iput v1, p0, LPW0;->o:I

    .line 14
    sget-object v1, Landroid/graphics/Paint$Style;->FILL_AND_STROKE:Landroid/graphics/Paint$Style;

    iput-object v1, p0, LPW0;->p:Landroid/graphics/Paint$Style;

    .line 15
    iput-object p1, p0, LPW0;->a:LBS1;

    .line 16
    iput-object v0, p0, LPW0;->b:LpZ;

    return-void
.end method

.method public constructor <init>(LPW0;)V
    .locals 2

    .line 17
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable$ConstantState;-><init>()V

    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, LPW0;->c:Landroid/content/res/ColorStateList;

    .line 19
    iput-object v0, p0, LPW0;->d:Landroid/content/res/ColorStateList;

    .line 20
    iput-object v0, p0, LPW0;->e:Landroid/content/res/ColorStateList;

    .line 21
    sget-object v1, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    iput-object v1, p0, LPW0;->f:Landroid/graphics/PorterDuff$Mode;

    .line 22
    iput-object v0, p0, LPW0;->g:Landroid/graphics/Rect;

    const/high16 v0, 0x3f800000    # 1.0f

    .line 23
    iput v0, p0, LPW0;->h:F

    .line 24
    iput v0, p0, LPW0;->i:F

    const/16 v0, 0xff

    .line 25
    iput v0, p0, LPW0;->k:I

    const/4 v0, 0x0

    .line 26
    iput v0, p0, LPW0;->l:F

    .line 27
    iput v0, p0, LPW0;->m:F

    const/4 v0, 0x0

    .line 28
    iput v0, p0, LPW0;->n:I

    .line 29
    iput v0, p0, LPW0;->o:I

    .line 30
    sget-object v0, Landroid/graphics/Paint$Style;->FILL_AND_STROKE:Landroid/graphics/Paint$Style;

    iput-object v0, p0, LPW0;->p:Landroid/graphics/Paint$Style;

    .line 31
    iget-object v0, p1, LPW0;->a:LBS1;

    iput-object v0, p0, LPW0;->a:LBS1;

    .line 32
    iget-object v0, p1, LPW0;->b:LpZ;

    iput-object v0, p0, LPW0;->b:LpZ;

    .line 33
    iget v0, p1, LPW0;->j:F

    iput v0, p0, LPW0;->j:F

    .line 34
    iget-object v0, p1, LPW0;->c:Landroid/content/res/ColorStateList;

    iput-object v0, p0, LPW0;->c:Landroid/content/res/ColorStateList;

    .line 35
    iget-object v0, p1, LPW0;->d:Landroid/content/res/ColorStateList;

    iput-object v0, p0, LPW0;->d:Landroid/content/res/ColorStateList;

    .line 36
    iget-object v0, p1, LPW0;->f:Landroid/graphics/PorterDuff$Mode;

    iput-object v0, p0, LPW0;->f:Landroid/graphics/PorterDuff$Mode;

    .line 37
    iget-object v0, p1, LPW0;->e:Landroid/content/res/ColorStateList;

    iput-object v0, p0, LPW0;->e:Landroid/content/res/ColorStateList;

    .line 38
    iget v0, p1, LPW0;->k:I

    iput v0, p0, LPW0;->k:I

    .line 39
    iget v0, p1, LPW0;->h:F

    iput v0, p0, LPW0;->h:F

    .line 40
    iget v0, p1, LPW0;->o:I

    iput v0, p0, LPW0;->o:I

    .line 41
    iget v0, p1, LPW0;->i:F

    iput v0, p0, LPW0;->i:F

    .line 42
    iget v0, p1, LPW0;->l:F

    iput v0, p0, LPW0;->l:F

    .line 43
    iget v0, p1, LPW0;->m:F

    iput v0, p0, LPW0;->m:F

    .line 44
    iget v0, p1, LPW0;->n:I

    iput v0, p0, LPW0;->n:I

    .line 45
    iget-object v0, p1, LPW0;->p:Landroid/graphics/Paint$Style;

    iput-object v0, p0, LPW0;->p:Landroid/graphics/Paint$Style;

    .line 46
    iget-object v0, p1, LPW0;->g:Landroid/graphics/Rect;

    if-eqz v0, :cond_0

    .line 47
    new-instance v0, Landroid/graphics/Rect;

    iget-object p1, p1, LPW0;->g:Landroid/graphics/Rect;

    invoke-direct {v0, p1}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    iput-object v0, p0, LPW0;->g:Landroid/graphics/Rect;

    :cond_0
    return-void
.end method


# virtual methods
.method public final getChangingConfigurations()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public newDrawable()Landroid/graphics/drawable/Drawable;
    .locals 2

    new-instance v0, LRW0;

    invoke-direct {v0, p0}, LRW0;-><init>(LPW0;)V

    const/4 v1, 0x1

    iput-boolean v1, v0, LRW0;->f:Z

    iput-boolean v1, v0, LRW0;->g:Z

    return-object v0
.end method
