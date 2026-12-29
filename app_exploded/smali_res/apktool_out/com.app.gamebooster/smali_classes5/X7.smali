.class public final LX7;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lmc0;

.field public final b:Loc0;

.field public c:Z

.field public d:Landroid/graphics/Typeface;

.field public final e:Landroid/content/res/AssetManager;

.field public final f:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/res/AssetManager;Ljava/lang/String;Loc0;Lmc0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p4, p0, LX7;->a:Lmc0;

    iput-object p3, p0, LX7;->b:Loc0;

    iput-object p1, p0, LX7;->e:Landroid/content/res/AssetManager;

    iput-object p2, p0, LX7;->f:Ljava/lang/String;

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, LX7;->a(Landroid/content/Context;)Landroid/graphics/Typeface;

    move-result-object p1

    iput-object p1, p0, LX7;->d:Landroid/graphics/Typeface;

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;)Landroid/graphics/Typeface;
    .locals 11

    iget-object v0, p0, LX7;->a:Lmc0;

    iget-object v0, v0, Lmc0;->a:Ljava/util/ArrayList;

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    new-instance v1, Landroid/graphics/Typeface$Builder;

    iget-object v2, p0, LX7;->e:Landroid/content/res/AssetManager;

    iget-object v3, p0, LX7;->f:Ljava/lang/String;

    invoke-direct {v1, v2, v3}, Landroid/graphics/Typeface$Builder;-><init>(Landroid/content/res/AssetManager;Ljava/lang/String;)V

    invoke-static {p1}, LpY0;->a(Landroid/content/Context;)LeR;

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1f

    const/4 v4, 0x0

    if-lt v2, v3, :cond_2

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v2

    invoke-static {v2}, Li8;->a(Landroid/content/res/Configuration;)I

    move-result v2

    const v3, 0x7fffffff

    if-ne v2, v3, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p1

    invoke-static {p1}, Li8;->a(Landroid/content/res/Configuration;)I

    move-result p1

    goto :goto_1

    :cond_2
    :goto_0
    move p1, v4

    :goto_1
    if-nez p1, :cond_3

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result p1

    new-array v2, p1, [Landroid/graphics/fonts/FontVariationAxis;

    :goto_2
    if-ge v4, p1, :cond_9

    new-instance v3, Landroid/graphics/fonts/FontVariationAxis;

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljc0;

    invoke-interface {v5}, Ljc0;->b()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljc0;

    invoke-interface {v6}, Ljc0;->a()F

    move-result v6

    invoke-direct {v3, v5, v6}, Landroid/graphics/fonts/FontVariationAxis;-><init>(Ljava/lang/String;F)V

    aput-object v3, v2, v4

    add-int/lit8 v4, v4, 0x1

    goto :goto_2

    :cond_3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v2

    move v3, v4

    :goto_3
    const-string v5, "wght"

    if-ge v3, v2, :cond_5

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljc0;

    invoke-interface {v6}, Ljc0;->b()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v2

    goto :goto_4

    :cond_4
    add-int/lit8 v3, v3, 0x1

    goto :goto_3

    :cond_5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v2

    add-int/lit8 v2, v2, 0x1

    :goto_4
    new-array v3, v2, [Landroid/graphics/fonts/FontVariationAxis;

    :goto_5
    if-ge v4, v2, :cond_8

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v6

    const/high16 v7, 0x447a0000    # 1000.0f

    const/high16 v8, 0x3f800000    # 1.0f

    if-ne v4, v6, :cond_6

    new-instance v6, Landroid/graphics/fonts/FontVariationAxis;

    const/high16 v9, 0x43c80000    # 400.0f

    int-to-float v10, p1

    add-float/2addr v10, v9

    invoke-static {v10, v8, v7}, Lfk0;->q(FFF)F

    move-result v7

    invoke-direct {v6, v5, v7}, Landroid/graphics/fonts/FontVariationAxis;-><init>(Ljava/lang/String;F)V

    goto :goto_6

    :cond_6
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljc0;

    invoke-interface {v6}, Ljc0;->b()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_7

    new-instance v6, Landroid/graphics/fonts/FontVariationAxis;

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljc0;

    invoke-interface {v9}, Ljc0;->a()F

    move-result v9

    int-to-float v10, p1

    add-float/2addr v9, v10

    invoke-static {v9, v8, v7}, Lfk0;->q(FFF)F

    move-result v7

    invoke-direct {v6, v5, v7}, Landroid/graphics/fonts/FontVariationAxis;-><init>(Ljava/lang/String;F)V

    goto :goto_6

    :cond_7
    new-instance v6, Landroid/graphics/fonts/FontVariationAxis;

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljc0;

    invoke-interface {v7}, Ljc0;->b()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljc0;

    invoke-interface {v8}, Ljc0;->a()F

    move-result v8

    invoke-direct {v6, v7, v8}, Landroid/graphics/fonts/FontVariationAxis;-><init>(Ljava/lang/String;F)V

    :goto_6
    aput-object v6, v3, v4

    add-int/lit8 v4, v4, 0x1

    goto :goto_5

    :cond_8
    move-object v2, v3

    :cond_9
    invoke-virtual {v1, v2}, Landroid/graphics/Typeface$Builder;->setFontVariationSettings([Landroid/graphics/fonts/FontVariationAxis;)Landroid/graphics/Typeface$Builder;

    move-result-object p1

    invoke-virtual {p1}, Landroid/graphics/Typeface$Builder;->build()Landroid/graphics/Typeface;

    move-result-object p1

    return-object p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, LX7;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, LX7;

    iget-object v1, p1, LX7;->f:Ljava/lang/String;

    iget-object v3, p0, LX7;->f:Ljava/lang/String;

    invoke-static {v3, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, LX7;->a:Lmc0;

    iget-object p1, p1, LX7;->a:Lmc0;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, LX7;->f:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, LX7;->a:Lmc0;

    iget-object v1, v1, Lmc0;->a:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Font(assetManager, path="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LX7;->f:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", weight="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LX7;->b:Loc0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", style="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "Normal"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
