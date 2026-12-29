.class public final Lm50;
.super LHj2;
.source "SourceFile"


# instance fields
.field public final e:Ljava/io/File;

.field public final f:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/io/File;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x1

    invoke-direct {p0, p1, p3, v0}, LHj2;-><init>(Landroid/content/Context;Ljava/lang/String;Z)V

    iput-object p2, p0, Lm50;->e:Ljava/io/File;

    const-string p1, "^lib/([^/]+)/([^/]+\\.so)$"

    iput-object p1, p0, Lm50;->f:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final b()Ljava/lang/String;
    .locals 1

    const-string v0, "ExtractFromZipSoSource"

    return-object v0
.end method

.method public final g()Lcom/facebook/soloader/e;
    .locals 1

    new-instance v0, Lcom/facebook/soloader/c;

    invoke-direct {v0, p0, p0}, Lcom/facebook/soloader/c;-><init>(Lm50;Lm50;)V

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lm50;->e:Ljava/io/File;

    :try_start_0
    invoke-virtual {v0}, Ljava/io/File;->getCanonicalPath()Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
