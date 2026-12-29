.class public final Lug0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJH1;
.implements LMv0;


# instance fields
.field public final a:Landroid/graphics/drawable/Drawable;

.field public final synthetic b:I


# direct methods
.method public constructor <init>(ILandroid/graphics/drawable/Drawable;)V
    .locals 0

    iput p1, p0, Lug0;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string p1, "Argument must not be null"

    invoke-static {p2, p1}, LH02;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p2, p0, Lug0;->a:Landroid/graphics/drawable/Drawable;

    return-void
.end method

.method private final b()V
    .locals 0

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Class;
    .locals 1

    iget v0, p0, Lug0;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lug0;->a:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    return-object v0

    :pswitch_0
    const-class v0, Ltg0;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final get()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lug0;->a:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    move-result-object v1

    if-nez v1, :cond_0

    return-object v0

    :cond_0
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable$ConstantState;->newDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    return-object v0
.end method

.method public final getSize()I
    .locals 4

    iget v0, p0, Lug0;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lug0;->a:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result v1

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    move-result v0

    mul-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x4

    const/4 v1, 0x1

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    return v0

    :pswitch_0
    iget-object v0, p0, Lug0;->a:Landroid/graphics/drawable/Drawable;

    check-cast v0, Ltg0;

    iget-object v0, v0, Ltg0;->a:LHc;

    iget-object v0, v0, LHc;->b:Ljava/lang/Object;

    check-cast v0, LAg0;

    iget-object v1, v0, LAg0;->a:LDZ1;

    iget-object v2, v1, LDZ1;->d:Ljava/nio/ByteBuffer;

    invoke-virtual {v2}, Ljava/nio/Buffer;->limit()I

    move-result v2

    iget-object v3, v1, LDZ1;->i:[B

    array-length v3, v3

    add-int/2addr v2, v3

    iget-object v1, v1, LDZ1;->j:[I

    array-length v1, v1

    mul-int/lit8 v1, v1, 0x4

    add-int/2addr v1, v2

    iget v0, v0, LAg0;->n:I

    add-int/2addr v1, v0

    return v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public initialize()V
    .locals 2

    iget v0, p0, Lug0;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lug0;->a:Landroid/graphics/drawable/Drawable;

    instance-of v1, v0, Landroid/graphics/drawable/BitmapDrawable;

    if-eqz v1, :cond_0

    check-cast v0, Landroid/graphics/drawable/BitmapDrawable;

    invoke-virtual {v0}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->prepareToDraw()V

    goto :goto_0

    :cond_0
    instance-of v1, v0, Ltg0;

    if-eqz v1, :cond_1

    check-cast v0, Ltg0;

    iget-object v0, v0, Ltg0;->a:LHc;

    iget-object v0, v0, LHc;->b:Ljava/lang/Object;

    check-cast v0, LAg0;

    iget-object v0, v0, LAg0;->l:Landroid/graphics/Bitmap;

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->prepareToDraw()V

    :cond_1
    :goto_0
    return-void

    :pswitch_0
    iget-object v0, p0, Lug0;->a:Landroid/graphics/drawable/Drawable;

    check-cast v0, Ltg0;

    iget-object v0, v0, Ltg0;->a:LHc;

    iget-object v0, v0, LHc;->b:Ljava/lang/Object;

    check-cast v0, LAg0;

    iget-object v0, v0, LAg0;->l:Landroid/graphics/Bitmap;

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->prepareToDraw()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final recycle()V
    .locals 7

    iget v0, p0, Lug0;->b:I

    packed-switch v0, :pswitch_data_0

    return-void

    :pswitch_0
    iget-object v0, p0, Lug0;->a:Landroid/graphics/drawable/Drawable;

    check-cast v0, Ltg0;

    invoke-virtual {v0}, Ltg0;->stop()V

    const/4 v1, 0x1

    iput-boolean v1, v0, Ltg0;->d:Z

    iget-object v0, v0, Ltg0;->a:LHc;

    iget-object v0, v0, LHc;->b:Ljava/lang/Object;

    check-cast v0, LAg0;

    iget-object v2, v0, LAg0;->d:LuH1;

    iget-object v3, v0, LAg0;->c:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    iget-object v3, v0, LAg0;->l:Landroid/graphics/Bitmap;

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    iget-object v5, v0, LAg0;->e:LJo;

    invoke-interface {v5, v3}, LJo;->b(Landroid/graphics/Bitmap;)V

    iput-object v4, v0, LAg0;->l:Landroid/graphics/Bitmap;

    :cond_0
    const/4 v3, 0x0

    iput-boolean v3, v0, LAg0;->f:Z

    iget-object v3, v0, LAg0;->i:Lxg0;

    if-eqz v3, :cond_1

    invoke-virtual {v2, v3}, LuH1;->i(Lh62;)V

    iput-object v4, v0, LAg0;->i:Lxg0;

    :cond_1
    iget-object v3, v0, LAg0;->k:Lxg0;

    if-eqz v3, :cond_2

    invoke-virtual {v2, v3}, LuH1;->i(Lh62;)V

    iput-object v4, v0, LAg0;->k:Lxg0;

    :cond_2
    iget-object v3, v0, LAg0;->m:Lxg0;

    if-eqz v3, :cond_3

    invoke-virtual {v2, v3}, LuH1;->i(Lh62;)V

    iput-object v4, v0, LAg0;->m:Lxg0;

    :cond_3
    iget-object v2, v0, LAg0;->a:LDZ1;

    iget-object v3, v2, LDZ1;->c:LbA2;

    iput-object v4, v2, LDZ1;->l:LBg0;

    iget-object v5, v2, LDZ1;->i:[B

    if-eqz v5, :cond_5

    iget-object v6, v3, LbA2;->b:Ljava/lang/Object;

    check-cast v6, LtK0;

    if-nez v6, :cond_4

    goto :goto_0

    :cond_4
    invoke-virtual {v6, v5}, LtK0;->k(Ljava/lang/Object;)V

    :cond_5
    :goto_0
    iget-object v5, v2, LDZ1;->j:[I

    if-eqz v5, :cond_7

    iget-object v6, v3, LbA2;->b:Ljava/lang/Object;

    check-cast v6, LtK0;

    if-nez v6, :cond_6

    goto :goto_1

    :cond_6
    invoke-virtual {v6, v5}, LtK0;->k(Ljava/lang/Object;)V

    :cond_7
    :goto_1
    iget-object v5, v2, LDZ1;->m:Landroid/graphics/Bitmap;

    if-eqz v5, :cond_8

    iget-object v6, v3, LbA2;->a:Ljava/lang/Object;

    check-cast v6, LJo;

    invoke-interface {v6, v5}, LJo;->b(Landroid/graphics/Bitmap;)V

    :cond_8
    iput-object v4, v2, LDZ1;->m:Landroid/graphics/Bitmap;

    iput-object v4, v2, LDZ1;->d:Ljava/nio/ByteBuffer;

    iput-object v4, v2, LDZ1;->s:Ljava/lang/Boolean;

    iget-object v2, v2, LDZ1;->e:[B

    if-eqz v2, :cond_a

    iget-object v3, v3, LbA2;->b:Ljava/lang/Object;

    check-cast v3, LtK0;

    if-nez v3, :cond_9

    goto :goto_2

    :cond_9
    invoke-virtual {v3, v2}, LtK0;->k(Ljava/lang/Object;)V

    :cond_a
    :goto_2
    iput-boolean v1, v0, LAg0;->j:Z

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
