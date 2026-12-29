.class public final Lcom/adapty/ui/AdaptyCustomVideoAsset$Companion;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/AdaptyCustomVideoAsset;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00082\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J&\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u000c\u001a\u00020\r2\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00082\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u0007\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/adapty/ui/AdaptyCustomVideoAsset$Companion;",
        "",
        "()V",
        "file",
        "Lcom/adapty/ui/AdaptyCustomVideoAsset;",
        "fileLocation",
        "Lcom/adapty/utils/FileLocation;",
        "preview",
        "Lcom/adapty/ui/AdaptyCustomImageAsset$Local;",
        "resolution",
        "Lcom/adapty/ui/AdaptyCustomVideoAsset$Resolution;",
        "remote",
        "url",
        "",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adapty/ui/AdaptyCustomVideoAsset$Companion;-><init>()V

    return-void
.end method

.method public static synthetic file$default(Lcom/adapty/ui/AdaptyCustomVideoAsset$Companion;Lcom/adapty/utils/FileLocation;Lcom/adapty/ui/AdaptyCustomImageAsset$Local;Lcom/adapty/ui/AdaptyCustomVideoAsset$Resolution;ILjava/lang/Object;)Lcom/adapty/ui/AdaptyCustomVideoAsset;
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/ui/AdaptyCustomVideoAsset$Companion;->file(Lcom/adapty/utils/FileLocation;Lcom/adapty/ui/AdaptyCustomImageAsset$Local;Lcom/adapty/ui/AdaptyCustomVideoAsset$Resolution;)Lcom/adapty/ui/AdaptyCustomVideoAsset;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic remote$default(Lcom/adapty/ui/AdaptyCustomVideoAsset$Companion;Ljava/lang/String;Lcom/adapty/ui/AdaptyCustomImageAsset$Local;Lcom/adapty/ui/AdaptyCustomVideoAsset$Resolution;ILjava/lang/Object;)Lcom/adapty/ui/AdaptyCustomVideoAsset;
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/ui/AdaptyCustomVideoAsset$Companion;->remote(Ljava/lang/String;Lcom/adapty/ui/AdaptyCustomImageAsset$Local;Lcom/adapty/ui/AdaptyCustomVideoAsset$Resolution;)Lcom/adapty/ui/AdaptyCustomVideoAsset;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final file(Lcom/adapty/utils/FileLocation;Lcom/adapty/ui/AdaptyCustomImageAsset$Local;)Lcom/adapty/ui/AdaptyCustomVideoAsset;
    .locals 7

    .line 1
    const-string v0, "fileLocation"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x4

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    invoke-static/range {v1 .. v6}, Lcom/adapty/ui/AdaptyCustomVideoAsset$Companion;->file$default(Lcom/adapty/ui/AdaptyCustomVideoAsset$Companion;Lcom/adapty/utils/FileLocation;Lcom/adapty/ui/AdaptyCustomImageAsset$Local;Lcom/adapty/ui/AdaptyCustomVideoAsset$Resolution;ILjava/lang/Object;)Lcom/adapty/ui/AdaptyCustomVideoAsset;

    move-result-object p1

    return-object p1
.end method

.method public final file(Lcom/adapty/utils/FileLocation;Lcom/adapty/ui/AdaptyCustomImageAsset$Local;Lcom/adapty/ui/AdaptyCustomVideoAsset$Resolution;)Lcom/adapty/ui/AdaptyCustomVideoAsset;
    .locals 8

    const-string v0, "fileLocation"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of v0, p1, Lcom/adapty/utils/FileLocation$Asset;

    if-eqz v0, :cond_0

    new-instance v0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source$AndroidAsset;

    check-cast p1, Lcom/adapty/utils/FileLocation$Asset;

    invoke-virtual {p1}, Lcom/adapty/utils/FileLocation$Asset;->getRelativePath()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source$AndroidAsset;-><init>(Ljava/lang/String;)V

    :goto_0
    move-object v2, v0

    goto :goto_1

    .line 3
    :cond_0
    instance-of v0, p1, Lcom/adapty/utils/FileLocation$Uri;

    if-eqz v0, :cond_3

    new-instance v0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source$Uri;

    check-cast p1, Lcom/adapty/utils/FileLocation$Uri;

    invoke-virtual {p1}, Lcom/adapty/utils/FileLocation$Uri;->getUri()Landroid/net/Uri;

    move-result-object p1

    invoke-direct {v0, p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source$Uri;-><init>(Landroid/net/Uri;)V

    goto :goto_0

    .line 4
    :goto_1
    new-instance p1, Lcom/adapty/ui/AdaptyCustomVideoAsset;

    .line 5
    new-instance v1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;

    const/4 v0, 0x0

    if-eqz p3, :cond_1

    .line 6
    invoke-virtual {p3}, Lcom/adapty/ui/AdaptyCustomVideoAsset$Resolution;->getHeight()I

    move-result v3

    goto :goto_2

    :cond_1
    move v3, v0

    :goto_2
    if-eqz p3, :cond_2

    .line 7
    invoke-virtual {p3}, Lcom/adapty/ui/AdaptyCustomVideoAsset$Resolution;->getWidth()I

    move-result v0

    :cond_2
    move v4, v0

    const/16 v6, 0x8

    const/4 v7, 0x0

    const/4 v5, 0x0

    .line 8
    invoke-direct/range {v1 .. v7}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source;IILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 9
    invoke-direct {p1, v1, p2}, Lcom/adapty/ui/AdaptyCustomVideoAsset;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;Lcom/adapty/ui/AdaptyCustomImageAsset;)V

    return-object p1

    .line 10
    :cond_3
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
.end method

.method public final remote(Ljava/lang/String;Lcom/adapty/ui/AdaptyCustomImageAsset$Local;)Lcom/adapty/ui/AdaptyCustomVideoAsset;
    .locals 7

    .line 1
    const-string v0, "url"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x4

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    invoke-static/range {v1 .. v6}, Lcom/adapty/ui/AdaptyCustomVideoAsset$Companion;->remote$default(Lcom/adapty/ui/AdaptyCustomVideoAsset$Companion;Ljava/lang/String;Lcom/adapty/ui/AdaptyCustomImageAsset$Local;Lcom/adapty/ui/AdaptyCustomVideoAsset$Resolution;ILjava/lang/Object;)Lcom/adapty/ui/AdaptyCustomVideoAsset;

    move-result-object p1

    return-object p1
.end method

.method public final remote(Ljava/lang/String;Lcom/adapty/ui/AdaptyCustomImageAsset$Local;Lcom/adapty/ui/AdaptyCustomVideoAsset$Resolution;)Lcom/adapty/ui/AdaptyCustomVideoAsset;
    .locals 8

    const-string v0, "url"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lcom/adapty/ui/AdaptyCustomVideoAsset;

    .line 3
    new-instance v1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;

    .line 4
    new-instance v2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source$Uri;

    .line 5
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    .line 6
    invoke-direct {v2, p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source$Uri;-><init>(Landroid/net/Uri;)V

    const/4 p1, 0x0

    if-eqz p3, :cond_0

    .line 7
    invoke-virtual {p3}, Lcom/adapty/ui/AdaptyCustomVideoAsset$Resolution;->getHeight()I

    move-result v3

    goto :goto_0

    :cond_0
    move v3, p1

    :goto_0
    if-eqz p3, :cond_1

    .line 8
    invoke-virtual {p3}, Lcom/adapty/ui/AdaptyCustomVideoAsset$Resolution;->getWidth()I

    move-result p1

    :cond_1
    move v4, p1

    const/16 v6, 0x8

    const/4 v7, 0x0

    const/4 v5, 0x0

    .line 9
    invoke-direct/range {v1 .. v7}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source;IILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 10
    invoke-direct {v0, v1, p2}, Lcom/adapty/ui/AdaptyCustomVideoAsset;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;Lcom/adapty/ui/AdaptyCustomImageAsset;)V

    return-object v0
.end method
