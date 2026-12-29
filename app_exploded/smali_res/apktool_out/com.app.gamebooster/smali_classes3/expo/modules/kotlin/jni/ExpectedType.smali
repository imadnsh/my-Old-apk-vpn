.class public final Lexpo/modules/kotlin/jni/ExpectedType;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u00002\u00020\u0001:\u0001\u000bJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u00060\u0005H\u0007\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\t\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000c"
    }
    d2 = {
        "Lexpo/modules/kotlin/jni/ExpectedType;",
        "",
        "",
        "getCombinedTypes",
        "()I",
        "",
        "Lexpo/modules/kotlin/jni/SingleType;",
        "getPossibleTypes",
        "()[Lexpo/modules/kotlin/jni/SingleType;",
        "getFirstType",
        "()Lexpo/modules/kotlin/jni/SingleType;",
        "fk0",
        "expo-modules-core_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final a:[Lexpo/modules/kotlin/jni/SingleType;

.field public final b:I


# direct methods
.method public varargs constructor <init>([LdH;)V
    .locals 7

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    array-length v1, p1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 6
    array-length v1, p1

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_0

    aget-object v4, p1, v3

    .line 7
    new-instance v5, Lexpo/modules/kotlin/jni/SingleType;

    const/4 v6, 0x0

    .line 8
    invoke-direct {v5, v4, v6}, Lexpo/modules/kotlin/jni/SingleType;-><init>(LdH;[Lexpo/modules/kotlin/jni/ExpectedType;)V

    .line 9
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    .line 10
    :cond_0
    new-array p1, v2, [Lexpo/modules/kotlin/jni/SingleType;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    .line 11
    check-cast p1, [Lexpo/modules/kotlin/jni/SingleType;

    array-length v0, p1

    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Lexpo/modules/kotlin/jni/SingleType;

    invoke-direct {p0, p1}, Lexpo/modules/kotlin/jni/ExpectedType;-><init>([Lexpo/modules/kotlin/jni/SingleType;)V

    return-void
.end method

.method public varargs constructor <init>([Lexpo/modules/kotlin/jni/SingleType;)V
    .locals 4

    const-string v0, "innerPossibleTypes"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lexpo/modules/kotlin/jni/ExpectedType;->a:[Lexpo/modules/kotlin/jni/SingleType;

    .line 3
    array-length v0, p1

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-ge v1, v0, :cond_0

    aget-object v3, p1, v1

    .line 4
    invoke-virtual {v3}, Lexpo/modules/kotlin/jni/SingleType;->getCppType()I

    move-result v3

    or-int/2addr v2, v3

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    iput v2, p0, Lexpo/modules/kotlin/jni/ExpectedType;->b:I

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 8

    instance-of v0, p1, Lexpo/modules/kotlin/jni/ExpectedType;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    iget-object v0, p0, Lexpo/modules/kotlin/jni/ExpectedType;->a:[Lexpo/modules/kotlin/jni/SingleType;

    array-length v2, v0

    check-cast p1, Lexpo/modules/kotlin/jni/ExpectedType;

    iget-object v3, p1, Lexpo/modules/kotlin/jni/ExpectedType;->a:[Lexpo/modules/kotlin/jni/SingleType;

    array-length v3, v3

    if-eq v2, v3, :cond_1

    return v1

    :cond_1
    array-length v2, v0

    move v3, v1

    :goto_0
    if-ge v3, v2, :cond_4

    aget-object v4, v0, v3

    iget-object v5, v4, Lexpo/modules/kotlin/jni/SingleType;->a:LdH;

    iget-object v6, p1, Lexpo/modules/kotlin/jni/ExpectedType;->a:[Lexpo/modules/kotlin/jni/SingleType;

    aget-object v6, v6, v3

    iget-object v7, v6, Lexpo/modules/kotlin/jni/SingleType;->a:LdH;

    if-eq v5, v7, :cond_2

    return v1

    :cond_2
    invoke-static {v4, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_3

    return v1

    :cond_3
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_4
    const/4 p1, 0x1

    return p1
.end method

.method public final getCombinedTypes()I
    .locals 1

    iget v0, p0, Lexpo/modules/kotlin/jni/ExpectedType;->b:I

    return v0
.end method

.method public final getFirstType()Lexpo/modules/kotlin/jni/SingleType;
    .locals 1

    iget-object v0, p0, Lexpo/modules/kotlin/jni/ExpectedType;->a:[Lexpo/modules/kotlin/jni/SingleType;

    invoke-static {v0}, Lli;->v0([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lexpo/modules/kotlin/jni/SingleType;

    return-object v0
.end method

.method public final getPossibleTypes()[Lexpo/modules/kotlin/jni/SingleType;
    .locals 1

    iget-object v0, p0, Lexpo/modules/kotlin/jni/ExpectedType;->a:[Lexpo/modules/kotlin/jni/SingleType;

    return-object v0
.end method

.method public final hashCode()I
    .locals 2

    iget v0, p0, Lexpo/modules/kotlin/jni/ExpectedType;->b:I

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lexpo/modules/kotlin/jni/ExpectedType;->a:[Lexpo/modules/kotlin/jni/SingleType;

    invoke-static {v1}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method
