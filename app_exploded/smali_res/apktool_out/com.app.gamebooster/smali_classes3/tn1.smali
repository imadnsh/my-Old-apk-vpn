.class public Ltn1;
.super Ln1;
.source "SourceFile"


# static fields
.field public static final c:Ltn1;


# instance fields
.field public final a:LHe2;

.field public final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Ltn1;

    sget-object v1, LHe2;->e:LHe2;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ltn1;-><init>(LHe2;I)V

    sput-object v0, Ltn1;->c:Ltn1;

    return-void
.end method

.method public constructor <init>(LHe2;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ltn1;->a:LHe2;

    iput p2, p0, Ltn1;->b:I

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;LTO0;)Ltn1;
    .locals 3

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    goto :goto_0

    :cond_0
    move v1, v0

    :goto_0
    iget-object v2, p0, Ltn1;->a:LHe2;

    invoke-virtual {v2, p1, v1, v0, p2}, LHe2;->u(Ljava/lang/Object;IILjava/lang/Object;)Ldm;

    move-result-object p1

    if-nez p1, :cond_1

    return-object p0

    :cond_1
    new-instance p2, Ltn1;

    iget-object v0, p1, Ldm;->c:Ljava/lang/Object;

    check-cast v0, LHe2;

    iget v1, p0, Ltn1;->b:I

    iget p1, p1, Ldm;->b:I

    add-int/2addr v1, p1

    invoke-direct {p2, v0, v1}, Ltn1;-><init>(LHe2;I)V

    return-object p2
.end method

.method public containsKey(Ljava/lang/Object;)Z
    .locals 3

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    goto :goto_0

    :cond_0
    move v1, v0

    :goto_0
    iget-object v2, p0, Ltn1;->a:LHe2;

    invoke-virtual {v2, v1, v0, p1}, LHe2;->d(IILjava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    goto :goto_0

    :cond_0
    move v1, v0

    :goto_0
    iget-object v2, p0, Ltn1;->a:LHe2;

    invoke-virtual {v2, v1, v0, p1}, LHe2;->g(IILjava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
