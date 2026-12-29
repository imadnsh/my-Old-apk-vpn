.class public final Liy;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Ljava/lang/Object;

.field public g:Lexpo/modules/clipboard/ImageFormat;

.field public h:Ljava/io/ByteArrayOutputStream;

.field public synthetic i:Ljava/lang/Object;

.field public j:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Liy;->i:Ljava/lang/Object;

    iget p1, p0, Liy;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Liy;->j:I

    const/4 p1, 0x0

    invoke-static {p1, p1, p1, p0}, LIK1;->h0(Lcom/facebook/react/bridge/ReactApplicationContext;Landroid/net/Uri;Lexpo/modules/clipboard/GetImageOptions;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
