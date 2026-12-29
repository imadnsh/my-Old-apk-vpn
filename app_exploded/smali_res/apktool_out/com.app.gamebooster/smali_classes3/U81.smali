.class public LU81;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lyw;
.implements LGG;
.implements LoX1;
.implements LbX1;
.implements LGg2;
.implements LIh;
.implements LJo;
.implements LPc1;
.implements LDD1;
.implements Lt40;
.implements Lb61;


# static fields
.field public static b:LU81;

.field public static final c:LU81;

.field public static final synthetic d:LU81;

.field public static final e:LU81;

.field public static final f:LU81;

.field public static final g:LU81;

.field public static final synthetic h:LU81;

.field public static final synthetic i:LU81;

.field public static final j:LyE;

.field public static final k:LU81;

.field public static final l:LU81;

.field public static final m:LU81;


# instance fields
.field public final synthetic a:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, LU81;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LU81;-><init>(I)V

    sput-object v0, LU81;->c:LU81;

    new-instance v0, LU81;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LU81;-><init>(I)V

    sput-object v0, LU81;->d:LU81;

    new-instance v0, LU81;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, LU81;-><init>(I)V

    sput-object v0, LU81;->e:LU81;

    new-instance v0, LU81;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, LU81;-><init>(I)V

    sput-object v0, LU81;->f:LU81;

    new-instance v0, LU81;

    invoke-direct {v0, v1}, LU81;-><init>(I)V

    sput-object v0, LU81;->g:LU81;

    new-instance v0, LU81;

    const/4 v1, 0x6

    invoke-direct {v0, v1}, LU81;-><init>(I)V

    sput-object v0, LU81;->h:LU81;

    new-instance v0, LU81;

    const/4 v1, 0x7

    invoke-direct {v0, v1}, LU81;-><init>(I)V

    sput-object v0, LU81;->i:LU81;

    new-instance v0, LyE;

    const-string v1, "PackageViewDescriptorFactory"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, LyE;-><init>(Ljava/lang/String;I)V

    sput-object v0, LU81;->j:LyE;

    new-instance v0, LU81;

    const/16 v1, 0x8

    invoke-direct {v0, v1}, LU81;-><init>(I)V

    sput-object v0, LU81;->k:LU81;

    new-instance v0, LU81;

    const/16 v1, 0x9

    invoke-direct {v0, v1}, LU81;-><init>(I)V

    sput-object v0, LU81;->l:LU81;

    new-instance v0, LU81;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, LU81;-><init>(I)V

    sput-object v0, LU81;->m:LU81;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LU81;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static j(Ldx;)Ldx;
    .locals 3

    invoke-static {p0}, LGR;->g(LlM;)LSc0;

    move-result-object v0

    sget-object v1, LJA0;->a:Ljava/lang/String;

    sget-object v1, LJA0;->k:Ljava/util/HashMap;

    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LRc0;

    if-eqz v0, :cond_0

    invoke-static {p0}, LIR;->e(LlM;)LhI0;

    move-result-object p0

    invoke-virtual {p0, v0}, LhI0;->j(LRc0;)Ldx;

    move-result-object p0

    return-object p0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Given class "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p0, " is not a read-only collection"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static k(LRc0;LhI0;)Ldx;
    .locals 1

    const-string v0, "builtIns"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LJA0;->a:Ljava/lang/String;

    sget-object v0, LJA0;->h:Ljava/util/HashMap;

    iget-object p0, p0, LRc0;->a:LSc0;

    invoke-virtual {v0, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lkx;

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Lkx;->a()LRc0;

    move-result-object p0

    invoke-virtual {p1, p0}, LhI0;->j(LRc0;)Ldx;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method


# virtual methods
.method public a(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;
    .locals 0

    invoke-static {p1, p2, p3}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object p1

    return-object p1
.end method

.method public b(Landroid/graphics/Bitmap;)V
    .locals 0

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V

    return-void
.end method

.method public c(Ljava/lang/String;)Z
    .locals 1

    const/4 v0, 0x0

    invoke-static {v0, p1}, Lcom/facebook/soloader/SoLoader;->n(ILjava/lang/String;)Z

    move-result p1

    return p1
.end method

.method public e(LcR;I[ILbJ0;[I)V
    .locals 0

    sget-object p1, LbJ0;->a:LbJ0;

    if-ne p4, p1, :cond_0

    const/4 p1, 0x0

    invoke-static {p2, p3, p5, p1}, LLh;->c(I[I[IZ)V

    return-void

    :cond_0
    const/4 p1, 0x1

    invoke-static {p3, p5, p1}, LLh;->b([I[IZ)V

    return-void
.end method

.method public f(I)V
    .locals 0

    return-void
.end method

.method public g()V
    .locals 0

    return-void
.end method

.method public getType()LtI0;
    .locals 2

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "This method should not be called"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public h(LBF1;)LEg2;
    .locals 1

    const-string v0, "javaTypeParameter"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public i(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;
    .locals 0

    invoke-static {p1, p2, p3}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object p1

    return-object p1
.end method

.method public l(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    invoke-static {p1, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public m(LlA0;)LsK1;
    .locals 1

    const-string v0, "javaElement"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LsK1;

    check-cast p1, LrF1;

    invoke-direct {v0, p1}, LsK1;-><init>(LrF1;)V

    return-object v0
.end method

.method public q(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LU81;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ljava/net/URL;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/net/URL;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "toString(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return-object p1

    :pswitch_0
    check-cast p1, Ljava/lang/Enum;

    if-eqz p1, :cond_1

    invoke-static {p1}, LYI;->Y(Ljava/lang/Enum;)Ljava/lang/Object;

    move-result-object p1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    return-object p1

    :pswitch_data_0
    .packed-switch 0x16
        :pswitch_0
    .end packed-switch
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    iget v0, p0, LU81;->a:I

    sparse-switch v0, :sswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :sswitch_0
    const-string v0, "Arrangement#End"

    return-object v0

    :sswitch_1
    const-string v0, "StructuralEqualityPolicy"

    return-object v0

    :sswitch_data_0
    .sparse-switch
        0x9 -> :sswitch_1
        0xc -> :sswitch_0
    .end sparse-switch
.end method

.method public w()Ljava/lang/Object;
    .locals 1

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    return-object v0
.end method
