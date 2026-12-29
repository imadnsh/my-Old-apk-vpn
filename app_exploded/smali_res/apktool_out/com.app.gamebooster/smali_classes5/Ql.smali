.class public final LQl;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LPl;

.field public final b:LPl;

.field public final c:F

.field public final d:F

.field public final e:F

.field public final f:F

.field public final g:F

.field public final h:F

.field public final i:I

.field public final j:I

.field public final k:I

.field public l:I


# direct methods
.method public constructor <init>(Landroid/content/Context;LPl;)V
    .locals 19

    move-object/from16 v1, p0

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    new-instance v0, LPl;

    invoke-direct {v0}, LPl;-><init>()V

    iput-object v0, v1, LQl;->b:LPl;

    if-nez p2, :cond_0

    new-instance v0, LPl;

    invoke-direct {v0}, LPl;-><init>()V

    goto :goto_0

    :cond_0
    move-object/from16 v0, p2

    :goto_0
    iget v2, v0, LPl;->a:I

    const/4 v8, 0x2

    const/4 v9, 0x1

    const/4 v10, 0x0

    if-eqz v2, :cond_5

    const-string v3, "badge"

    :try_start_0
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    invoke-virtual {v4, v2}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    move-result-object v4

    :cond_1
    invoke-interface {v4}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    move-result v5

    if-eq v5, v8, :cond_2

    if-ne v5, v9, :cond_1

    :cond_2
    if-ne v5, v8, :cond_4

    invoke-interface {v4}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v3}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-static {v4}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object v2
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-interface {v2}, Landroid/util/AttributeSet;->getStyleAttribute()I

    move-result v3

    move/from16 v18, v3

    move-object v3, v2

    move/from16 v2, v18

    goto :goto_2

    :catch_0
    move-exception v0

    goto :goto_1

    :catch_1
    move-exception v0

    goto :goto_1

    :cond_3
    :try_start_1
    new-instance v0, Lorg/xmlpull/v1/XmlPullParserException;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Must have a <"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, "> start tag"

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v0, v3}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    new-instance v0, Lorg/xmlpull/v1/XmlPullParserException;

    const-string v3, "No start tag found"

    invoke-direct {v0, v3}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_1
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    :goto_1
    new-instance v3, Landroid/content/res/Resources$NotFoundException;

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "Can\'t load badge resource ID #0x"

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v3, v2}, Landroid/content/res/Resources$NotFoundException;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    throw v3

    :cond_5
    const/4 v2, 0x0

    move-object v3, v2

    move v2, v10

    :goto_2
    if-nez v2, :cond_6

    const v2, 0x7f1405ad

    :cond_6
    move v6, v2

    sget-object v4, LRv1;->c:[I

    new-array v7, v10, [I

    const v5, 0x7f040071

    move-object/from16 v2, p1

    invoke-static/range {v2 .. v7}, LeM;->g0(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Landroid/content/res/TypedArray;

    move-result-object v3

    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    const/4 v5, 0x5

    const/4 v6, -0x1

    invoke-virtual {v3, v5, v6}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v7

    int-to-float v7, v7

    iput v7, v1, LQl;->c:F

    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    const v11, 0x7f07037c

    invoke-virtual {v7, v11}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v7

    iput v7, v1, LQl;->i:I

    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    const v11, 0x7f07037f

    invoke-virtual {v7, v11}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v7

    iput v7, v1, LQl;->j:I

    const/16 v7, 0xf

    invoke-virtual {v3, v7, v6}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v7

    int-to-float v7, v7

    iput v7, v1, LQl;->d:F

    const/16 v7, 0xd

    const v11, 0x7f0700ec

    invoke-virtual {v4, v11}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v12

    invoke-virtual {v3, v7, v12}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v7

    iput v7, v1, LQl;->e:F

    const/16 v7, 0x12

    const v12, 0x7f0700f0

    invoke-virtual {v4, v12}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v13

    invoke-virtual {v3, v7, v13}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v7

    iput v7, v1, LQl;->g:F

    invoke-virtual {v4, v11}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v7

    const/4 v11, 0x4

    invoke-virtual {v3, v11, v7}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v7

    iput v7, v1, LQl;->f:F

    invoke-virtual {v4, v12}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v7

    const/16 v12, 0xe

    invoke-virtual {v3, v12, v7}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v7

    iput v7, v1, LQl;->h:F

    const/16 v7, 0x19

    invoke-virtual {v3, v7, v9}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    iput v7, v1, LQl;->k:I

    invoke-virtual {v3, v8, v10}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    iput v7, v1, LQl;->l:I

    iget-object v7, v1, LQl;->b:LPl;

    iget v13, v0, LPl;->i:I

    const/4 v14, -0x2

    if-ne v13, v14, :cond_7

    const/16 v13, 0xff

    :cond_7
    iput v13, v7, LPl;->i:I

    iget v13, v0, LPl;->k:I

    if-eq v13, v14, :cond_8

    iput v13, v7, LPl;->k:I

    goto :goto_3

    :cond_8
    const/16 v7, 0x18

    invoke-virtual {v3, v7}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v13

    if-eqz v13, :cond_9

    iget-object v6, v1, LQl;->b:LPl;

    invoke-virtual {v3, v7, v10}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    iput v7, v6, LPl;->k:I

    goto :goto_3

    :cond_9
    iget-object v7, v1, LQl;->b:LPl;

    iput v6, v7, LPl;->k:I

    :goto_3
    iget-object v6, v0, LPl;->j:Ljava/lang/String;

    const/16 v7, 0x8

    if-eqz v6, :cond_a

    iget-object v13, v1, LQl;->b:LPl;

    iput-object v6, v13, LPl;->j:Ljava/lang/String;

    goto :goto_4

    :cond_a
    invoke-virtual {v3, v7}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v6

    if-eqz v6, :cond_b

    iget-object v6, v1, LQl;->b:LPl;

    invoke-virtual {v3, v7}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v13

    iput-object v13, v6, LPl;->j:Ljava/lang/String;

    :cond_b
    :goto_4
    iget-object v6, v1, LQl;->b:LPl;

    iget-object v13, v0, LPl;->o:Ljava/lang/CharSequence;

    iput-object v13, v6, LPl;->o:Ljava/lang/CharSequence;

    iget-object v13, v0, LPl;->p:Ljava/lang/CharSequence;

    if-nez v13, :cond_c

    const v13, 0x7f1301ab

    invoke-virtual {v2, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v13

    :cond_c
    iput-object v13, v6, LPl;->p:Ljava/lang/CharSequence;

    iget-object v6, v1, LQl;->b:LPl;

    iget v13, v0, LPl;->q:I

    if-nez v13, :cond_d

    const v13, 0x7f110006

    :cond_d
    iput v13, v6, LPl;->q:I

    iget v13, v0, LPl;->r:I

    if-nez v13, :cond_e

    const v13, 0x7f1301bc

    :cond_e
    iput v13, v6, LPl;->r:I

    iget-object v13, v0, LPl;->t:Ljava/lang/Boolean;

    if-eqz v13, :cond_10

    invoke-virtual {v13}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v13

    if-eqz v13, :cond_f

    goto :goto_5

    :cond_f
    move v13, v10

    goto :goto_6

    :cond_10
    :goto_5
    move v13, v9

    :goto_6
    invoke-static {v13}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v13

    iput-object v13, v6, LPl;->t:Ljava/lang/Boolean;

    iget-object v6, v1, LQl;->b:LPl;

    iget v13, v0, LPl;->l:I

    if-ne v13, v14, :cond_11

    const/16 v13, 0x16

    invoke-virtual {v3, v13, v14}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v13

    :cond_11
    iput v13, v6, LPl;->l:I

    iget-object v6, v1, LQl;->b:LPl;

    iget v13, v0, LPl;->m:I

    if-ne v13, v14, :cond_12

    const/16 v13, 0x17

    invoke-virtual {v3, v13, v14}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v13

    :cond_12
    iput v13, v6, LPl;->m:I

    iget-object v6, v1, LQl;->b:LPl;

    iget-object v13, v0, LPl;->e:Ljava/lang/Integer;

    const v14, 0x7f1401f2

    const/4 v15, 0x6

    if-nez v13, :cond_13

    invoke-virtual {v3, v15, v14}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v13

    goto :goto_7

    :cond_13
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v13

    :goto_7
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    iput-object v13, v6, LPl;->e:Ljava/lang/Integer;

    iget-object v6, v1, LQl;->b:LPl;

    iget-object v13, v0, LPl;->f:Ljava/lang/Integer;

    const/4 v7, 0x7

    if-nez v13, :cond_14

    invoke-virtual {v3, v7, v10}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v13

    goto :goto_8

    :cond_14
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v13

    :goto_8
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    iput-object v13, v6, LPl;->f:Ljava/lang/Integer;

    iget-object v6, v1, LQl;->b:LPl;

    iget-object v13, v0, LPl;->g:Ljava/lang/Integer;

    if-nez v13, :cond_15

    const/16 v13, 0x10

    invoke-virtual {v3, v13, v14}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v13

    goto :goto_9

    :cond_15
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v13

    :goto_9
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    iput-object v13, v6, LPl;->g:Ljava/lang/Integer;

    iget-object v6, v1, LQl;->b:LPl;

    iget-object v13, v0, LPl;->h:Ljava/lang/Integer;

    if-nez v13, :cond_16

    const/16 v13, 0x11

    invoke-virtual {v3, v13, v10}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v13

    goto :goto_a

    :cond_16
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v13

    :goto_a
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    iput-object v13, v6, LPl;->h:Ljava/lang/Integer;

    iget-object v6, v1, LQl;->b:LPl;

    iget-object v13, v0, LPl;->b:Ljava/lang/Integer;

    if-nez v13, :cond_17

    invoke-static {v2, v3, v9}, LYI;->k(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    move-result-object v13

    invoke-virtual {v13}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result v13

    goto :goto_b

    :cond_17
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v13

    :goto_b
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    iput-object v13, v6, LPl;->b:Ljava/lang/Integer;

    iget-object v6, v1, LQl;->b:LPl;

    iget-object v13, v0, LPl;->d:Ljava/lang/Integer;

    const/16 v14, 0x9

    if-nez v13, :cond_18

    const v13, 0x7f1402d7

    invoke-virtual {v3, v14, v13}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v13

    goto :goto_c

    :cond_18
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v13

    :goto_c
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    iput-object v13, v6, LPl;->d:Ljava/lang/Integer;

    iget-object v6, v0, LPl;->c:Ljava/lang/Integer;

    const/16 v13, 0xc

    const/4 v14, 0x3

    if-eqz v6, :cond_19

    iget-object v2, v1, LQl;->b:LPl;

    iput-object v6, v2, LPl;->c:Ljava/lang/Integer;

    goto/16 :goto_e

    :cond_19
    const/16 v6, 0xa

    invoke-virtual {v3, v6}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v16

    if-eqz v16, :cond_1a

    iget-object v5, v1, LQl;->b:LPl;

    invoke-static {v2, v3, v6}, LYI;->k(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iput-object v2, v5, LPl;->c:Ljava/lang/Integer;

    goto :goto_e

    :cond_1a
    iget-object v6, v1, LQl;->b:LPl;

    iget-object v6, v6, LPl;->d:Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    sget-object v7, Lcw1;->x:[I

    invoke-virtual {v2, v6, v7}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    move-result-object v7

    const/4 v15, 0x0

    invoke-virtual {v7, v10, v15}, Landroid/content/res/TypedArray;->getDimension(IF)F

    invoke-static {v2, v7, v14}, LYI;->k(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    move-result-object v17

    invoke-static {v2, v7, v11}, LYI;->k(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    invoke-static {v2, v7, v5}, LYI;->k(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    invoke-virtual {v7, v8, v10}, Landroid/content/res/TypedArray;->getInt(II)I

    invoke-virtual {v7, v9, v9}, Landroid/content/res/TypedArray;->getInt(II)I

    invoke-virtual {v7, v13}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v5

    if-eqz v5, :cond_1b

    move v5, v13

    goto :goto_d

    :cond_1b
    const/16 v5, 0xa

    :goto_d
    invoke-virtual {v7, v5, v10}, Landroid/content/res/TypedArray;->getResourceId(II)I

    invoke-virtual {v7, v5}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    invoke-virtual {v7, v12, v10}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    const/4 v5, 0x6

    invoke-static {v2, v7, v5}, LYI;->k(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    const/4 v5, 0x7

    invoke-virtual {v7, v5, v15}, Landroid/content/res/TypedArray;->getFloat(IF)F

    const/16 v5, 0x8

    invoke-virtual {v7, v5, v15}, Landroid/content/res/TypedArray;->getFloat(IF)F

    const/16 v5, 0x9

    invoke-virtual {v7, v5, v15}, Landroid/content/res/TypedArray;->getFloat(IF)F

    invoke-virtual {v7}, Landroid/content/res/TypedArray;->recycle()V

    sget-object v5, LRv1;->y:[I

    invoke-virtual {v2, v6, v5}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    move-result-object v2

    invoke-virtual {v2, v10}, Landroid/content/res/TypedArray;->hasValue(I)Z

    invoke-virtual {v2, v10, v15}, Landroid/content/res/TypedArray;->getFloat(IF)F

    invoke-virtual {v2, v14}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v5

    if-eqz v5, :cond_1c

    move v9, v14

    :cond_1c
    invoke-virtual {v2, v9}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    iget-object v2, v1, LQl;->b:LPl;

    invoke-virtual/range {v17 .. v17}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, v2, LPl;->c:Ljava/lang/Integer;

    :goto_e
    iget-object v2, v1, LQl;->b:LPl;

    iget-object v5, v0, LPl;->s:Ljava/lang/Integer;

    if-nez v5, :cond_1d

    const v5, 0x800035

    invoke-virtual {v3, v14, v5}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    goto :goto_f

    :cond_1d
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    :goto_f
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, v2, LPl;->s:Ljava/lang/Integer;

    iget-object v2, v1, LQl;->b:LPl;

    iget-object v5, v0, LPl;->u:Ljava/lang/Integer;

    if-nez v5, :cond_1e

    const v5, 0x7f07037d

    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v5

    invoke-virtual {v3, v13, v5}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v5

    goto :goto_10

    :cond_1e
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    :goto_10
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, v2, LPl;->u:Ljava/lang/Integer;

    iget-object v2, v1, LQl;->b:LPl;

    iget-object v5, v0, LPl;->v:Ljava/lang/Integer;

    if-nez v5, :cond_1f

    const v5, 0x7f0700f2

    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v4

    const/16 v5, 0xb

    invoke-virtual {v3, v5, v4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v4

    goto :goto_11

    :cond_1f
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v4

    :goto_11
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iput-object v4, v2, LPl;->v:Ljava/lang/Integer;

    iget-object v2, v1, LQl;->b:LPl;

    iget-object v4, v0, LPl;->w:Ljava/lang/Integer;

    if-nez v4, :cond_20

    const/16 v4, 0x13

    invoke-virtual {v3, v4, v10}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v4

    goto :goto_12

    :cond_20
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    :goto_12
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iput-object v4, v2, LPl;->w:Ljava/lang/Integer;

    iget-object v2, v1, LQl;->b:LPl;

    iget-object v4, v0, LPl;->x:Ljava/lang/Integer;

    if-nez v4, :cond_21

    const/16 v4, 0x1a

    invoke-virtual {v3, v4, v10}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v4

    goto :goto_13

    :cond_21
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    :goto_13
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iput-object v4, v2, LPl;->x:Ljava/lang/Integer;

    iget-object v2, v1, LQl;->b:LPl;

    iget-object v4, v0, LPl;->y:Ljava/lang/Integer;

    if-nez v4, :cond_22

    iget-object v4, v2, LPl;->w:Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    const/16 v5, 0x14

    invoke-virtual {v3, v5, v4}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v4

    goto :goto_14

    :cond_22
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    :goto_14
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iput-object v4, v2, LPl;->y:Ljava/lang/Integer;

    iget-object v2, v1, LQl;->b:LPl;

    iget-object v4, v0, LPl;->z:Ljava/lang/Integer;

    if-nez v4, :cond_23

    iget-object v4, v2, LPl;->x:Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    const/16 v5, 0x1b

    invoke-virtual {v3, v5, v4}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v4

    goto :goto_15

    :cond_23
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    :goto_15
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iput-object v4, v2, LPl;->z:Ljava/lang/Integer;

    iget-object v2, v1, LQl;->b:LPl;

    iget-object v4, v0, LPl;->C:Ljava/lang/Integer;

    if-nez v4, :cond_24

    const/16 v4, 0x15

    invoke-virtual {v3, v4, v10}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v4

    goto :goto_16

    :cond_24
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    :goto_16
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iput-object v4, v2, LPl;->C:Ljava/lang/Integer;

    iget-object v2, v1, LQl;->b:LPl;

    iget-object v4, v0, LPl;->A:Ljava/lang/Integer;

    if-nez v4, :cond_25

    move v4, v10

    goto :goto_17

    :cond_25
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    :goto_17
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iput-object v4, v2, LPl;->A:Ljava/lang/Integer;

    iget-object v2, v1, LQl;->b:LPl;

    iget-object v4, v0, LPl;->B:Ljava/lang/Integer;

    if-nez v4, :cond_26

    move v4, v10

    goto :goto_18

    :cond_26
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    :goto_18
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iput-object v4, v2, LPl;->B:Ljava/lang/Integer;

    iget-object v2, v1, LQl;->b:LPl;

    iget-object v4, v0, LPl;->D:Ljava/lang/Boolean;

    if-nez v4, :cond_27

    invoke-virtual {v3, v10, v10}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v4

    goto :goto_19

    :cond_27
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    :goto_19
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    iput-object v4, v2, LPl;->D:Ljava/lang/Boolean;

    invoke-virtual {v3}, Landroid/content/res/TypedArray;->recycle()V

    iget-object v2, v0, LPl;->n:Ljava/util/Locale;

    if-nez v2, :cond_28

    iget-object v2, v1, LQl;->b:LPl;

    sget-object v3, Ljava/util/Locale$Category;->FORMAT:Ljava/util/Locale$Category;

    invoke-static {v3}, Ljava/util/Locale;->getDefault(Ljava/util/Locale$Category;)Ljava/util/Locale;

    move-result-object v3

    iput-object v3, v2, LPl;->n:Ljava/util/Locale;

    goto :goto_1a

    :cond_28
    iget-object v3, v1, LQl;->b:LPl;

    iput-object v2, v3, LPl;->n:Ljava/util/Locale;

    :goto_1a
    iput-object v0, v1, LQl;->a:LPl;

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    iget-object v0, p0, LQl;->b:LPl;

    iget-object v0, v0, LPl;->j:Ljava/lang/String;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method
