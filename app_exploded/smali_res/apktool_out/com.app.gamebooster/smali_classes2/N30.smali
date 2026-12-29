.class public final LN30;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LF92;

.field public final b:LF92;

.field public final c:LF92;

.field public final d:LF92;

.field public final e:LF92;

.field public final f:LF92;

.field public final g:LF92;

.field public final h:LF92;


# direct methods
.method public constructor <init>(LF92;LF92;LF92;LF92;LF92;LF92;LF92;LF92;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN30;->a:LF92;

    iput-object p2, p0, LN30;->b:LF92;

    iput-object p3, p0, LN30;->c:LF92;

    iput-object p4, p0, LN30;->d:LF92;

    iput-object p5, p0, LN30;->e:LF92;

    iput-object p6, p0, LN30;->f:LF92;

    iput-object p7, p0, LN30;->g:LF92;

    iput-object p8, p0, LN30;->h:LF92;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, LN30;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, LN30;

    iget-object v1, p0, LN30;->a:LF92;

    iget-object v3, p1, LN30;->a:LF92;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, LN30;->b:LF92;

    iget-object v3, p1, LN30;->b:LF92;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, LN30;->c:LF92;

    iget-object v3, p1, LN30;->c:LF92;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, LN30;->d:LF92;

    iget-object v3, p1, LN30;->d:LF92;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, LN30;->e:LF92;

    iget-object v3, p1, LN30;->e:LF92;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    return v2

    :cond_6
    iget-object v1, p0, LN30;->f:LF92;

    iget-object v3, p1, LN30;->f:LF92;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    return v2

    :cond_7
    iget-object v1, p0, LN30;->g:LF92;

    iget-object v3, p1, LN30;->g:LF92;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    return v2

    :cond_8
    iget-object v1, p0, LN30;->h:LF92;

    iget-object p1, p1, LN30;->h:LF92;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_9

    return v2

    :cond_9
    return v0
.end method

.method public final hashCode()I
    .locals 3

    iget-object v0, p0, LN30;->a:LF92;

    invoke-virtual {v0}, LF92;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, LN30;->b:LF92;

    invoke-static {v0, v1, v2}, LMm1;->g(IILF92;)I

    move-result v0

    iget-object v2, p0, LN30;->c:LF92;

    invoke-static {v0, v1, v2}, LMm1;->g(IILF92;)I

    move-result v0

    iget-object v2, p0, LN30;->d:LF92;

    invoke-static {v0, v1, v2}, LMm1;->g(IILF92;)I

    move-result v0

    iget-object v2, p0, LN30;->e:LF92;

    invoke-static {v0, v1, v2}, LMm1;->g(IILF92;)I

    move-result v0

    iget-object v2, p0, LN30;->f:LF92;

    invoke-static {v0, v1, v2}, LMm1;->g(IILF92;)I

    move-result v0

    iget-object v2, p0, LN30;->g:LF92;

    invoke-static {v0, v1, v2}, LMm1;->g(IILF92;)I

    move-result v0

    iget-object v1, p0, LN30;->h:LF92;

    invoke-virtual {v1}, LF92;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "appTypographyStyles(headingsText800="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LN30;->a:LF92;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", headingsText700="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LN30;->b:LF92;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", headingsText600="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LN30;->c:LF92;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", headingsText500="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LN30;->d:LF92;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", paragraphText400="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LN30;->e:LF92;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", paragraphText300="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LN30;->f:LF92;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", labelText200="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LN30;->g:LF92;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", labelText100="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LN30;->h:LF92;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
