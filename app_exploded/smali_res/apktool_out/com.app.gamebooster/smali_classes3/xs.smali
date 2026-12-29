.class public final Lxs;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final c:Lv42;


# instance fields
.field public final a:I

.field public final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ly2;

    const/16 v1, 0xe

    invoke-direct {v0, v1}, Ly2;-><init>(I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    sput-object v0, Lxs;->c:Lv42;

    return-void
.end method

.method public constructor <init>(II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lxs;->a:I

    iput p2, p0, Lxs;->b:I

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
    const-class v2, Lxs;

    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_2

    return v2

    :cond_2
    const-string v1, "null cannot be cast to non-null type com.facebook.imagepipeline.common.BytesRange"

    invoke-static {p1, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lxs;

    iget v1, p0, Lxs;->a:I

    iget v3, p1, Lxs;->a:I

    if-ne v1, v3, :cond_3

    iget v1, p0, Lxs;->b:I

    iget p1, p1, Lxs;->b:I

    if-ne v1, p1, :cond_3

    return v0

    :cond_3
    return v2
.end method

.method public final hashCode()I
    .locals 2

    iget v0, p0, Lxs;->a:I

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lxs;->b:I

    add-int/2addr v0, v1

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    iget v0, p0, Lxs;->a:I

    invoke-static {v0}, LTA1;->d(I)Ljava/lang/String;

    move-result-object v0

    iget v1, p0, Lxs;->b:I

    invoke-static {v1}, LTA1;->d(I)Ljava/lang/String;

    move-result-object v1

    filled-new-array {v0, v1}, [Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x2

    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x0

    const-string v2, "%s-%s"

    invoke-static {v1, v2, v0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
