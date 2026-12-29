.class public final Lexpo/modules/kotlin/jni/SingleType;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0011\u0010\u0008\u001a\u0004\u0018\u00010\u0005H\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\u0007\u00a8\u0006\t"
    }
    d2 = {
        "Lexpo/modules/kotlin/jni/SingleType;",
        "",
        "",
        "getCppType",
        "()I",
        "Lexpo/modules/kotlin/jni/ExpectedType;",
        "getFirstParameterType",
        "()Lexpo/modules/kotlin/jni/ExpectedType;",
        "getSecondParameterType",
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
.field public final a:LdH;

.field public final b:[Lexpo/modules/kotlin/jni/ExpectedType;


# direct methods
.method public constructor <init>(LdH;[Lexpo/modules/kotlin/jni/ExpectedType;)V
    .locals 1

    const-string v0, "expectedCppType"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lexpo/modules/kotlin/jni/SingleType;->a:LdH;

    iput-object p2, p0, Lexpo/modules/kotlin/jni/SingleType;->b:[Lexpo/modules/kotlin/jni/ExpectedType;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    const-class v2, Lexpo/modules/kotlin/jni/SingleType;

    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_2

    return v2

    :cond_2
    const-string v1, "null cannot be cast to non-null type expo.modules.kotlin.jni.SingleType"

    invoke-static {p1, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lexpo/modules/kotlin/jni/SingleType;

    iget-object v1, p0, Lexpo/modules/kotlin/jni/SingleType;->a:LdH;

    iget-object v3, p1, Lexpo/modules/kotlin/jni/SingleType;->a:LdH;

    if-eq v1, v3, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lexpo/modules/kotlin/jni/SingleType;->b:[Lexpo/modules/kotlin/jni/ExpectedType;

    iget-object p1, p1, Lexpo/modules/kotlin/jni/SingleType;->b:[Lexpo/modules/kotlin/jni/ExpectedType;

    invoke-static {v1, p1}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    return v2

    :cond_4
    return v0
.end method

.method public final getCppType()I
    .locals 1

    iget-object v0, p0, Lexpo/modules/kotlin/jni/SingleType;->a:LdH;

    iget v0, v0, LdH;->b:I

    return v0
.end method

.method public final getFirstParameterType()Lexpo/modules/kotlin/jni/ExpectedType;
    .locals 2

    iget-object v0, p0, Lexpo/modules/kotlin/jni/SingleType;->b:[Lexpo/modules/kotlin/jni/ExpectedType;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    aget-object v0, v0, v1

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final getSecondParameterType()Lexpo/modules/kotlin/jni/ExpectedType;
    .locals 2

    iget-object v0, p0, Lexpo/modules/kotlin/jni/SingleType;->b:[Lexpo/modules/kotlin/jni/ExpectedType;

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    aget-object v0, v0, v1

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, Lexpo/modules/kotlin/jni/SingleType;->a:LdH;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lexpo/modules/kotlin/jni/SingleType;->b:[Lexpo/modules/kotlin/jni/ExpectedType;

    if-eqz v1, :cond_0

    invoke-static {v1}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    move-result v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    add-int/2addr v0, v1

    return v0
.end method
