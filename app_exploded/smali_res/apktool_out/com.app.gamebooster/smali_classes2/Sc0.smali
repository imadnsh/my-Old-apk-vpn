.class public final LSc0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final e:Lo41;


# instance fields
.field public final a:Ljava/lang/String;

.field public transient b:LRc0;

.field public transient c:LSc0;

.field public transient d:Lo41;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-string v0, "<root>"

    invoke-static {v0}, Lo41;->g(Ljava/lang/String;)Lo41;

    move-result-object v0

    sput-object v0, LSc0;->e:Lo41;

    const-string v0, "\\."

    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v0

    const-string v1, "compile(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(LRc0;Ljava/lang/String;)V
    .locals 1

    const-string v0, "fqName"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, LSc0;->a:Ljava/lang/String;

    .line 3
    iput-object p1, p0, LSc0;->b:LRc0;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, LSc0;->a:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;LSc0;Lo41;)V
    .locals 0

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object p1, p0, LSc0;->a:Ljava/lang/String;

    .line 8
    iput-object p2, p0, LSc0;->c:LSc0;

    .line 9
    iput-object p3, p0, LSc0;->d:Lo41;

    return-void
.end method

.method public static final e(LSc0;)Ljava/util/List;
    .locals 1

    invoke-virtual {p0}, LSc0;->c()Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    return-object p0

    :cond_0
    iget-object v0, p0, LSc0;->c:LSc0;

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, LSc0;->c()Z

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {p0}, LSc0;->b()V

    iget-object v0, p0, LSc0;->c:LSc0;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    :goto_0
    invoke-static {v0}, LSc0;->e(LSc0;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {p0}, LSc0;->f()Lo41;

    move-result-object p0

    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-object v0

    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "root"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public final a(Lo41;)LSc0;
    .locals 2

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LSc0;->c()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lo41;->b()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, LSc0;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x2e

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lo41;->b()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :goto_0
    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v1, LSc0;

    invoke-direct {v1, v0, p0, p1}, LSc0;-><init>(Ljava/lang/String;LSc0;Lo41;)V

    return-object v1
.end method

.method public final b()V
    .locals 7

    iget-object v0, p0, LSc0;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    const/4 v4, -0x1

    if-ltz v1, :cond_3

    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v5

    const/16 v6, 0x2e

    if-ne v5, v6, :cond_0

    if-nez v3, :cond_0

    goto :goto_2

    :cond_0
    const/16 v6, 0x60

    if-ne v5, v6, :cond_1

    xor-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_1
    const/16 v6, 0x5c

    if-ne v5, v6, :cond_2

    add-int/lit8 v1, v1, -0x1

    :cond_2
    :goto_1
    add-int/2addr v1, v4

    goto :goto_0

    :cond_3
    move v1, v4

    :goto_2
    if-ltz v1, :cond_4

    add-int/lit8 v3, v1, 0x1

    invoke-virtual {v0, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v3

    const-string v4, "substring(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v3}, Lo41;->d(Ljava/lang/String;)Lo41;

    move-result-object v3

    iput-object v3, p0, LSc0;->d:Lo41;

    new-instance v3, LSc0;

    invoke-virtual {v0, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v3, v0}, LSc0;-><init>(Ljava/lang/String;)V

    iput-object v3, p0, LSc0;->c:LSc0;

    return-void

    :cond_4
    invoke-static {v0}, Lo41;->d(Ljava/lang/String;)Lo41;

    move-result-object v0

    iput-object v0, p0, LSc0;->d:Lo41;

    sget-object v0, LRc0;->c:LRc0;

    iget-object v0, v0, LRc0;->a:LSc0;

    iput-object v0, p0, LSc0;->c:LSc0;

    return-void
.end method

.method public final c()Z
    .locals 1

    iget-object v0, p0, LSc0;->a:Ljava/lang/String;

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final d()Z
    .locals 4

    iget-object v0, p0, LSc0;->b:LRc0;

    if-nez v0, :cond_1

    const/16 v0, 0x3c

    const/4 v1, 0x6

    iget-object v2, p0, LSc0;->a:Ljava/lang/String;

    const/4 v3, 0x0

    invoke-static {v2, v0, v3, v1}, Lx12;->H0(Ljava/lang/CharSequence;CII)I

    move-result v0

    if-gez v0, :cond_0

    goto :goto_0

    :cond_0
    return v3

    :cond_1
    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, LSc0;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, LSc0;

    iget-object p1, p1, LSc0;->a:Ljava/lang/String;

    iget-object v1, p0, LSc0;->a:Ljava/lang/String;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    return v2

    :cond_2
    return v0
.end method

.method public final f()Lo41;
    .locals 2

    iget-object v0, p0, LSc0;->d:Lo41;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    invoke-virtual {p0}, LSc0;->c()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0}, LSc0;->b()V

    iget-object v0, p0, LSc0;->d:Lo41;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    return-object v0

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "root"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final g()LRc0;
    .locals 1

    iget-object v0, p0, LSc0;->b:LRc0;

    if-nez v0, :cond_0

    new-instance v0, LRc0;

    invoke-direct {v0, p0}, LRc0;-><init>(LSc0;)V

    iput-object v0, p0, LSc0;->b:LRc0;

    :cond_0
    return-object v0
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, LSc0;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    invoke-virtual {p0}, LSc0;->c()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, LSc0;->e:Lo41;

    invoke-virtual {v0}, Lo41;->b()Ljava/lang/String;

    move-result-object v0

    const-string v1, "asString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0

    :cond_0
    iget-object v0, p0, LSc0;->a:Ljava/lang/String;

    return-object v0
.end method
