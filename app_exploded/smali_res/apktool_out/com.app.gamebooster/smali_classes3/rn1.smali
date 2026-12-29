.class public final Lrn1;
.super Ltn1;
.source "SourceFile"

# interfaces
.implements Lsn1;


# static fields
.field public static final d:Lrn1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lrn1;

    sget-object v1, LHe2;->e:LHe2;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ltn1;-><init>(LHe2;I)V

    sput-object v0, Lrn1;->d:Lrn1;

    return-void
.end method


# virtual methods
.method public final b(Ldv1;LEl2;)Lrn1;
    .locals 3

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result v0

    const/4 v1, 0x0

    iget-object v2, p0, Ltn1;->a:LHe2;

    invoke-virtual {v2, p1, v0, v1, p2}, LHe2;->u(Ljava/lang/Object;IILjava/lang/Object;)Ldm;

    move-result-object p1

    if-nez p1, :cond_0

    return-object p0

    :cond_0
    new-instance p2, Lrn1;

    iget-object v0, p1, Ldm;->c:Ljava/lang/Object;

    check-cast v0, LHe2;

    iget v1, p0, Ltn1;->b:I

    iget p1, p1, Ldm;->b:I

    add-int/2addr v1, p1

    invoke-direct {p2, v0, v1}, Ltn1;-><init>(LHe2;I)V

    return-object p2
.end method

.method public final bridge containsKey(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, Ldv1;

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    check-cast p1, Ldv1;

    invoke-super {p0, p1}, Ltn1;->containsKey(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final bridge containsValue(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, LEl2;

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    check-cast p1, LEl2;

    invoke-super {p0, p1}, Ln1;->containsValue(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final bridge get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    instance-of v0, p1, Ldv1;

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    check-cast p1, Ldv1;

    invoke-super {p0, p1}, Ltn1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LEl2;

    return-object p1
.end method

.method public final bridge getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    instance-of v0, p1, Ldv1;

    if-nez v0, :cond_0

    return-object p2

    :cond_0
    check-cast p1, Ldv1;

    check-cast p2, LEl2;

    invoke-super {p0, p1, p2}, Ljava/util/Map;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LEl2;

    return-object p1
.end method
