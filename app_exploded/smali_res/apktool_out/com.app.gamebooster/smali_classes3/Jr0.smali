.class public final LJr0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final n:Ljava/util/HashSet;


# instance fields
.field public a:Landroid/net/Uri;

.field public b:LHr0;

.field public c:I

.field public d:LFH1;

.field public e:LLJ1;

.field public f:Lar0;

.field public g:LGr0;

.field public h:Z

.field public i:Z

.field public j:LZr1;

.field public k:LDq1;

.field public l:Lxs;

.field public m:LBV;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    sput-object v0, LJr0;->n:Ljava/util/HashSet;

    return-void
.end method

.method public static b(LIr0;)LJr0;
    .locals 2

    iget-object v0, p0, LIr0;->b:Landroid/net/Uri;

    invoke-static {v0}, LJr0;->d(Landroid/net/Uri;)LJr0;

    move-result-object v0

    iget-object v1, p0, LIr0;->g:Lar0;

    iput-object v1, v0, LJr0;->f:Lar0;

    iget-object v1, p0, LIr0;->j:Lxs;

    iput-object v1, v0, LJr0;->l:Lxs;

    iget-object v1, p0, LIr0;->a:LGr0;

    iput-object v1, v0, LJr0;->g:LGr0;

    invoke-virtual {p0}, LIr0;->a()Z

    move-result v1

    iput-boolean v1, v0, LJr0;->i:Z

    iget-object v1, p0, LIr0;->l:LHr0;

    iput-object v1, v0, LJr0;->b:LHr0;

    iget v1, p0, LIr0;->m:I

    iput v1, v0, LJr0;->c:I

    iget-object v1, p0, LIr0;->p:LDq1;

    iput-object v1, v0, LJr0;->k:LDq1;

    iget-boolean v1, p0, LIr0;->e:Z

    iput-boolean v1, v0, LJr0;->h:Z

    iget-object v1, p0, LIr0;->k:LZr1;

    iput-object v1, v0, LJr0;->j:LZr1;

    iget-object v1, p0, LIr0;->h:LFH1;

    iput-object v1, v0, LJr0;->d:LFH1;

    iget-object v1, p0, LIr0;->i:LLJ1;

    iput-object v1, v0, LJr0;->e:LLJ1;

    iget-object p0, p0, LIr0;->q:LBV;

    iput-object p0, v0, LJr0;->m:LBV;

    return-object v0
.end method

.method public static c(Landroid/net/Uri;)Z
    .locals 3

    sget-object v0, LJr0;->n:Ljava/util/HashSet;

    if-eqz v0, :cond_2

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {p0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 p0, 0x1

    return p0

    :cond_2
    :goto_0
    const/4 p0, 0x0

    return p0
.end method

.method public static d(Landroid/net/Uri;)LJr0;
    .locals 4

    new-instance v0, LJr0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v1, 0x0

    iput-object v1, v0, LJr0;->a:Landroid/net/Uri;

    sget-object v2, LHr0;->b:LHr0;

    iput-object v2, v0, LJr0;->b:LHr0;

    const/4 v2, 0x0

    iput v2, v0, LJr0;->c:I

    iput-object v1, v0, LJr0;->d:LFH1;

    iput-object v1, v0, LJr0;->e:LLJ1;

    sget-object v3, Lar0;->c:Lar0;

    iput-object v3, v0, LJr0;->f:Lar0;

    sget-object v3, LGr0;->b:LGr0;

    iput-object v3, v0, LJr0;->g:LGr0;

    iput-boolean v2, v0, LJr0;->h:Z

    iput-boolean v2, v0, LJr0;->i:Z

    sget-object v2, LZr1;->d:LZr1;

    iput-object v2, v0, LJr0;->j:LZr1;

    iput-object v1, v0, LJr0;->k:LDq1;

    iput-object v1, v0, LJr0;->l:Lxs;

    iput-object v1, v0, LJr0;->m:LBV;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p0, v0, LJr0;->a:Landroid/net/Uri;

    return-object v0
.end method


# virtual methods
.method public final a()LIr0;
    .locals 2

    iget-object v0, p0, LJr0;->a:Landroid/net/Uri;

    if-eqz v0, :cond_5

    invoke-static {v0}, LCk2;->b(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "res"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, LJr0;->a:Landroid/net/Uri;

    invoke-virtual {v0}, Landroid/net/Uri;->isAbsolute()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LJr0;->a:Landroid/net/Uri;

    invoke-virtual {v0}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    :try_start_0
    iget-object v0, p0, LJr0;->a:Landroid/net/Uri;

    invoke-virtual {v0}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    new-instance v0, Lcom/facebook/imagepipeline/request/ImageRequestBuilder$BuilderException;

    const-string v1, "Resource URI path must be a resource id."

    invoke-direct {v0, v1}, Lcom/facebook/imagepipeline/request/ImageRequestBuilder$BuilderException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_0
    new-instance v0, Lcom/facebook/imagepipeline/request/ImageRequestBuilder$BuilderException;

    const-string v1, "Resource URI must not be empty"

    invoke-direct {v0, v1}, Lcom/facebook/imagepipeline/request/ImageRequestBuilder$BuilderException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    new-instance v0, Lcom/facebook/imagepipeline/request/ImageRequestBuilder$BuilderException;

    const-string v1, "Resource URI path must be absolute."

    invoke-direct {v0, v1}, Lcom/facebook/imagepipeline/request/ImageRequestBuilder$BuilderException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    :goto_0
    iget-object v0, p0, LJr0;->a:Landroid/net/Uri;

    invoke-static {v0}, LCk2;->b(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "asset"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    iget-object v0, p0, LJr0;->a:Landroid/net/Uri;

    invoke-virtual {v0}, Landroid/net/Uri;->isAbsolute()Z

    move-result v0

    if-eqz v0, :cond_3

    goto :goto_1

    :cond_3
    new-instance v0, Lcom/facebook/imagepipeline/request/ImageRequestBuilder$BuilderException;

    const-string v1, "Asset URI path must be absolute."

    invoke-direct {v0, v1}, Lcom/facebook/imagepipeline/request/ImageRequestBuilder$BuilderException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    :goto_1
    new-instance v0, LIr0;

    invoke-direct {v0, p0}, LIr0;-><init>(LJr0;)V

    return-object v0

    :cond_5
    new-instance v0, Lcom/facebook/imagepipeline/request/ImageRequestBuilder$BuilderException;

    const-string v1, "Source must be set!"

    invoke-direct {v0, v1}, Lcom/facebook/imagepipeline/request/ImageRequestBuilder$BuilderException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
