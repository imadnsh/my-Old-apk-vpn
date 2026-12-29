.class public final Lo01;
.super LRn;
.source "SourceFile"


# static fields
.field public static final g:Lo01;

.field public static final h:Lo01;


# instance fields
.field public final f:Z


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, Lo01;

    const/4 v1, 0x2

    const/4 v2, 0x0

    filled-new-array {v1, v1, v2}, [I

    move-result-object v3

    invoke-direct {v0, v3, v2}, Lo01;-><init>([IZ)V

    sput-object v0, Lo01;->g:Lo01;

    iget v3, v0, LRn;->c:I

    iget v0, v0, LRn;->b:I

    const/4 v4, 0x1

    if-ne v0, v4, :cond_0

    const/16 v5, 0x9

    if-ne v3, v5, :cond_0

    new-instance v0, Lo01;

    filled-new-array {v1, v2, v2}, [I

    move-result-object v1

    invoke-direct {v0, v1, v2}, Lo01;-><init>([IZ)V

    goto :goto_0

    :cond_0
    new-instance v1, Lo01;

    add-int/2addr v3, v4

    filled-new-array {v0, v3, v2}, [I

    move-result-object v0

    invoke-direct {v1, v0, v2}, Lo01;-><init>([IZ)V

    move-object v0, v1

    :goto_0
    sput-object v0, Lo01;->h:Lo01;

    new-instance v0, Lo01;

    new-array v1, v2, [I

    invoke-direct {v0, v1, v2}, Lo01;-><init>([IZ)V

    return-void
.end method

.method public constructor <init>([IZ)V
    .locals 1

    const-string v0, "versionArray"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    array-length v0, p1

    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object p1

    invoke-direct {p0, p1}, LRn;-><init>([I)V

    iput-boolean p2, p0, Lo01;->f:Z

    return-void
.end method


# virtual methods
.method public final b(Lo01;)Z
    .locals 5

    const-string v0, "metadataVersionFromLanguageVersion"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, Lo01;->f:Z

    if-eqz v0, :cond_0

    sget-object v0, Lo01;->g:Lo01;

    goto :goto_0

    :cond_0
    sget-object v0, Lo01;->h:Lo01;

    :goto_0
    iget v1, v0, LRn;->b:I

    iget v2, p1, LRn;->b:I

    if-le v1, v2, :cond_1

    goto :goto_1

    :cond_1
    if-ge v1, v2, :cond_2

    goto :goto_2

    :cond_2
    iget v1, v0, LRn;->c:I

    iget v2, p1, LRn;->c:I

    if-le v1, v2, :cond_3

    :goto_1
    move-object p1, v0

    :cond_3
    :goto_2
    iget v0, p0, LRn;->c:I

    const/4 v1, 0x1

    const/4 v2, 0x0

    iget v3, p0, LRn;->b:I

    if-ne v3, v1, :cond_4

    if-nez v0, :cond_4

    goto :goto_3

    :cond_4
    if-nez v3, :cond_5

    :goto_3
    return v2

    :cond_5
    iget v4, p1, LRn;->b:I

    if-le v3, v4, :cond_6

    goto :goto_4

    :cond_6
    if-ge v3, v4, :cond_7

    goto :goto_5

    :cond_7
    iget p1, p1, LRn;->c:I

    if-le v0, p1, :cond_8

    :goto_4
    move v2, v1

    :cond_8
    :goto_5
    xor-int/lit8 p1, v2, 0x1

    return p1
.end method
