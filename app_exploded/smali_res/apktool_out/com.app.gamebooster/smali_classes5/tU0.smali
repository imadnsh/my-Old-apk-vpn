.class public final LtU0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/ref/WeakReference;

.field public b:Z

.field public c:Ljava/lang/String;

.field public d:Landroid/widget/ImageView$ScaleType;

.field public e:Ljava/lang/String;

.field public f:Ljava/lang/Boolean;

.field public g:Ljava/lang/Boolean;

.field public h:Lcom/facebook/react/bridge/ReadableArray;

.field public i:Lcom/facebook/react/bridge/ReadableArray;

.field public j:LOG1;

.field public k:Ljava/lang/Integer;

.field public l:Ljava/lang/String;

.field public m:Ljava/lang/String;

.field public n:Ljava/lang/String;

.field public o:Ljava/lang/Float;

.field public p:Ljava/lang/Boolean;

.field public q:Ljava/lang/Boolean;

.field public r:Ljava/lang/Float;


# direct methods
.method public constructor <init>(LlU0;)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, LtU0;->a:Ljava/lang/ref/WeakReference;

    new-instance v0, LsU0;

    invoke-direct {v0, p1}, LsU0;-><init>(LlU0;)V

    invoke-virtual {p1, v0}, LlU0;->setFontAssetDelegate(LCb0;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 12

    iget-object v0, p0, LtU0;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LlU0;

    if-nez v0, :cond_0

    goto/16 :goto_c

    :cond_0
    iget-object v1, v0, LlU0;->h:LIU0;

    iget-object v2, p0, LtU0;->i:Lcom/facebook/react/bridge/ReadableArray;

    const/4 v3, 0x0

    if-eqz v2, :cond_4

    invoke-interface {v2}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v4

    if-lez v4, :cond_4

    new-instance v4, Lx72;

    invoke-direct {v4, v0}, Lx72;-><init>(LlU0;)V

    invoke-interface {v2}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v5

    move v6, v3

    :goto_0
    if-ge v6, v5, :cond_3

    invoke-interface {v2, v6}, Lcom/facebook/react/bridge/ReadableArray;->getMap(I)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v7

    if-nez v7, :cond_1

    goto :goto_1

    :cond_1
    const-string v8, "find"

    invoke-interface {v7, v8}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const-string v9, "replace"

    invoke-interface {v7, v9}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    iget-object v9, v4, Lx72;->a:Ljava/util/HashMap;

    invoke-virtual {v9, v8, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v7, v4, Lx72;->b:LlU0;

    if-eqz v7, :cond_2

    invoke-virtual {v7}, LlU0;->invalidate()V

    :cond_2
    :goto_1
    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_3
    invoke-virtual {v0, v4}, LlU0;->setTextDelegate(Lx72;)V

    :cond_4
    iget-object v2, p0, LtU0;->l:Ljava/lang/String;

    const/4 v4, 0x0

    if-eqz v2, :cond_5

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v5

    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v5

    new-instance v6, Ljava/io/ByteArrayInputStream;

    invoke-virtual {v2}, Ljava/lang/String;->getBytes()[B

    move-result-object v2

    invoke-direct {v6, v2}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    invoke-virtual {v0, v6, v5}, LlU0;->f(Ljava/io/InputStream;Ljava/lang/String;)V

    iput-object v4, p0, LtU0;->l:Ljava/lang/String;

    :cond_5
    iget-object v2, p0, LtU0;->m:Ljava/lang/String;

    if-eqz v2, :cond_7

    new-instance v5, Ljava/io/File;

    invoke-direct {v5, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5}, Ljava/io/File;->exists()Z

    move-result v6

    if-eqz v6, :cond_6

    invoke-static {v5, v5}, LMm1;->i(Ljava/io/File;Ljava/io/File;)Ljava/io/FileInputStream;

    move-result-object v5

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v5, v2}, LlU0;->f(Ljava/io/InputStream;Ljava/lang/String;)V

    goto :goto_2

    :cond_6
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v5

    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v2, v5}, LlU0;->h(Ljava/lang/String;Ljava/lang/String;)V

    :goto_2
    iput-object v4, p0, LtU0;->m:Ljava/lang/String;

    :cond_7
    iget-object v2, p0, LtU0;->n:Ljava/lang/String;

    if-eqz v2, :cond_e

    new-instance v5, Ljava/io/File;

    invoke-direct {v5, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5}, Ljava/io/File;->exists()Z

    move-result v6

    if-eqz v6, :cond_8

    new-instance v1, Ljava/util/zip/ZipInputStream;

    invoke-static {v5, v5}, LMm1;->i(Ljava/io/File;Ljava/io/File;)Ljava/io/FileInputStream;

    move-result-object v3

    invoke-direct {v1, v3}, Ljava/util/zip/ZipInputStream;-><init>(Ljava/io/InputStream;)V

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, LlU0;->g(Ljava/util/zip/ZipInputStream;Ljava/lang/String;)V

    iput-object v4, p0, LtU0;->n:Ljava/lang/String;

    return-void

    :cond_8
    :try_start_0
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v5

    invoke-virtual {v5}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_3

    :catchall_0
    move-exception v5

    invoke-static {v5}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v5

    :goto_3
    instance-of v6, v5, LiI1;

    if-eqz v6, :cond_9

    move-object v5, v4

    :cond_9
    check-cast v5, Ljava/lang/String;

    if-eqz v5, :cond_c

    const-string v1, "file"

    invoke-virtual {v5, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_b

    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    invoke-virtual {v1}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_a

    new-instance v3, Ljava/io/File;

    invoke-direct {v3, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    new-instance v1, Ljava/util/zip/ZipInputStream;

    invoke-static {v3, v3}, LMm1;->i(Ljava/io/File;Ljava/io/File;)Ljava/io/FileInputStream;

    move-result-object v3

    invoke-direct {v1, v3}, Ljava/util/zip/ZipInputStream;-><init>(Ljava/io/InputStream;)V

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, LlU0;->g(Ljava/util/zip/ZipInputStream;Ljava/lang/String;)V

    goto :goto_4

    :cond_a
    const-string v0, "URI path is null for asset: "

    invoke-virtual {v0, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "lottie-react-native"

    invoke-static {v1, v0}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_4

    :cond_b
    invoke-virtual {v0, v2}, LlU0;->setAnimationFromUrl(Ljava/lang/String;)V

    :goto_4
    iput-object v4, p0, LtU0;->n:Ljava/lang/String;

    return-void

    :cond_c
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v6

    invoke-virtual {v6}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v6

    const-string v7, "raw"

    invoke-virtual {v5, v2, v7, v6}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v5

    if-nez v5, :cond_d

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Animation for "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " was not found in raw resources"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "message"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "ReactNative"

    invoke-static {v1, v0}, Lv50;->h(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_d
    invoke-virtual {v0, v5}, LlU0;->setAnimation(I)V

    iput-boolean v3, p0, LtU0;->b:Z

    iput-object v4, p0, LtU0;->n:Ljava/lang/String;

    :cond_e
    iget-boolean v2, p0, LtU0;->b:Z

    if-eqz v2, :cond_f

    iget-object v2, p0, LtU0;->c:Ljava/lang/String;

    invoke-virtual {v0, v2}, LlU0;->setAnimation(Ljava/lang/String;)V

    iput-boolean v3, p0, LtU0;->b:Z

    :cond_f
    iget-object v2, p0, LtU0;->o:Ljava/lang/Float;

    if-eqz v2, :cond_10

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-virtual {v0, v2}, LlU0;->setProgress(F)V

    iput-object v4, p0, LtU0;->o:Ljava/lang/Float;

    :cond_10
    iget-object v2, p0, LtU0;->p:Ljava/lang/Boolean;

    if-eqz v2, :cond_12

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_11

    const/4 v2, -0x1

    goto :goto_5

    :cond_11
    move v2, v3

    :goto_5
    invoke-virtual {v0, v2}, LlU0;->setRepeatCount(I)V

    iput-object v4, p0, LtU0;->p:Ljava/lang/Boolean;

    :cond_12
    iget-object v2, p0, LtU0;->q:Ljava/lang/Boolean;

    if-eqz v2, :cond_13

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_13

    invoke-virtual {v1}, LIU0;->j()Z

    move-result v2

    if-nez v2, :cond_13

    invoke-virtual {v0}, LlU0;->e()V

    :cond_13
    iget-object v2, p0, LtU0;->r:Ljava/lang/Float;

    if-eqz v2, :cond_14

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-virtual {v0, v2}, LlU0;->setSpeed(F)V

    iput-object v4, p0, LtU0;->r:Ljava/lang/Float;

    :cond_14
    iget-object v2, p0, LtU0;->d:Landroid/widget/ImageView$ScaleType;

    if-eqz v2, :cond_15

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    iput-object v4, p0, LtU0;->d:Landroid/widget/ImageView$ScaleType;

    :cond_15
    iget-object v2, p0, LtU0;->j:LOG1;

    if-eqz v2, :cond_16

    invoke-virtual {v0, v2}, LlU0;->setRenderMode(LOG1;)V

    iput-object v4, p0, LtU0;->j:LOG1;

    :cond_16
    iget-object v2, p0, LtU0;->k:Ljava/lang/Integer;

    if-eqz v2, :cond_17

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    invoke-virtual {v0, v2, v4}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    :cond_17
    iget-object v2, p0, LtU0;->e:Ljava/lang/String;

    if-eqz v2, :cond_18

    invoke-virtual {v0, v2}, LlU0;->setImageAssetsFolder(Ljava/lang/String;)V

    iput-object v4, p0, LtU0;->e:Ljava/lang/String;

    :cond_18
    iget-object v2, p0, LtU0;->f:Ljava/lang/Boolean;

    if-eqz v2, :cond_19

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    invoke-virtual {v0, v2}, LlU0;->d(Z)V

    iput-object v4, p0, LtU0;->f:Ljava/lang/Boolean;

    :cond_19
    iget-object v2, p0, LtU0;->g:Ljava/lang/Boolean;

    if-eqz v2, :cond_1a

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    invoke-virtual {v0, v2}, LlU0;->setSafeMode(Z)V

    iput-object v4, p0, LtU0;->g:Ljava/lang/Boolean;

    :cond_1a
    iget-object v2, p0, LtU0;->h:Lcom/facebook/react/bridge/ReadableArray;

    if-eqz v2, :cond_22

    invoke-interface {v2}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v4

    if-lez v4, :cond_22

    invoke-interface {v2}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v4

    move v5, v3

    :goto_6
    if-ge v5, v4, :cond_22

    invoke-interface {v2, v5}, Lcom/facebook/react/bridge/ReadableArray;->getMap(I)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v6

    if-nez v6, :cond_1b

    goto/16 :goto_b

    :cond_1b
    const-string v7, "color"

    invoke-interface {v6, v7}, Lcom/facebook/react/bridge/ReadableMap;->getType(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v8

    sget-object v9, Lcom/facebook/react/bridge/ReadableType;->Map:Lcom/facebook/react/bridge/ReadableType;

    if-ne v8, v9, :cond_1d

    invoke-interface {v6, v7}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v7

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v8

    const-string v9, "getContext(...)"

    invoke-static {v8, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v7, v8}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v7

    if-eqz v7, :cond_1c

    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v7

    goto :goto_7

    :cond_1c
    move v7, v3

    goto :goto_7

    :cond_1d
    invoke-interface {v6, v7}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v7

    :goto_7
    const-string v8, "keypath"

    invoke-interface {v6, v8}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v8, ".**"

    invoke-static {v6, v8}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v8, "."

    invoke-static {v8}, Ljava/util/regex/Pattern;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const-string v9, "quote(...)"

    invoke-static {v8, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v8}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v8

    const-string v9, "compile(...)"

    invoke-static {v8, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v9, "input"

    invoke-static {v6, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v3}, Lx12;->V0(I)V

    invoke-virtual {v8, v6}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v8

    invoke-virtual {v8}, Ljava/util/regex/Matcher;->find()Z

    move-result v9

    if-nez v9, :cond_1e

    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v6

    goto :goto_8

    :cond_1e
    new-instance v9, Ljava/util/ArrayList;

    const/16 v10, 0xa

    invoke-direct {v9, v10}, Ljava/util/ArrayList;-><init>(I)V

    move v10, v3

    :cond_1f
    invoke-virtual {v8}, Ljava/util/regex/Matcher;->start()I

    move-result v11

    invoke-virtual {v6, v10, v11}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v8}, Ljava/util/regex/Matcher;->end()I

    move-result v10

    invoke-virtual {v8}, Ljava/util/regex/Matcher;->find()Z

    move-result v11

    if-nez v11, :cond_1f

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v8

    invoke-virtual {v6, v10, v8}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v9, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object v6, v9

    :goto_8
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v8

    if-nez v8, :cond_21

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v8

    invoke-interface {v6, v8}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v8

    :goto_9
    invoke-interface {v8}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v9

    if-eqz v9, :cond_21

    invoke-interface {v8}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v9

    if-nez v9, :cond_20

    goto :goto_9

    :cond_20
    check-cast v6, Ljava/lang/Iterable;

    invoke-interface {v8}, Ljava/util/ListIterator;->nextIndex()I

    move-result v8

    add-int/lit8 v8, v8, 0x1

    invoke-static {v6, v8}, Ltz;->p1(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v6

    goto :goto_a

    :cond_21
    sget-object v6, Ls00;->a:Ls00;

    :goto_a
    check-cast v6, Ljava/util/Collection;

    new-array v8, v3, [Ljava/lang/String;

    invoke-interface {v6, v8}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v6

    check-cast v6, [Ljava/lang/String;

    new-instance v8, LXF0;

    array-length v9, v6

    invoke-static {v6, v9}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v6

    check-cast v6, [Ljava/lang/String;

    invoke-direct {v8, v6}, LXF0;-><init>([Ljava/lang/String;)V

    new-instance v6, LwU1;

    invoke-direct {v6, v7}, LwU1;-><init>(I)V

    new-instance v7, LHw0;

    invoke-direct {v7, v6}, LHw0;-><init>(LwU1;)V

    sget-object v6, LNU0;->I:Landroid/graphics/ColorFilter;

    invoke-virtual {v1, v8, v6, v7}, LIU0;->a(LXF0;Ljava/lang/Object;LHw0;)V

    :goto_b
    add-int/lit8 v5, v5, 0x1

    goto/16 :goto_6

    :cond_22
    :goto_c
    return-void
.end method
