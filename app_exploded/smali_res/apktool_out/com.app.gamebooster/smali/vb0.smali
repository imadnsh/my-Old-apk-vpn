.class public final synthetic Lvb0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, Lvb0;->a:I

    iput-object p1, p0, Lvb0;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onGlobalFocusChanged(Landroid/view/View;Landroid/view/View;)V
    .locals 12

    iget v0, p0, Lvb0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lvb0;->b:Ljava/lang/Object;

    check-cast v0, LeG0;

    instance-of v1, p2, Landroid/widget/EditText;

    if-eqz v1, :cond_0

    check-cast p2, Landroid/widget/EditText;

    invoke-virtual {p2}, Landroid/view/View;->getId()I

    move-result p2

    iput p2, v0, LeG0;->k:I

    iget-object p2, v0, LeG0;->a:LcZ;

    iget-object v1, v0, LeG0;->c:LS92;

    iget-boolean v2, v0, LeG0;->h:Z

    if-eqz v2, :cond_0

    if-eqz p1, :cond_0

    invoke-virtual {p2}, Landroid/view/View;->getId()I

    move-result p1

    new-instance v2, LIG0;

    iget v3, v0, LeG0;->e:I

    invoke-virtual {p2}, Landroid/view/View;->getId()I

    move-result v4

    sget-object v5, LIG0;->g:LHG0;

    iget-wide v6, v0, LeG0;->f:D

    const/4 v10, 0x0

    iget v11, v0, LeG0;->k:I

    const-wide/high16 v8, 0x3ff0000000000000L    # 1.0

    invoke-direct/range {v2 .. v11}, LIG0;-><init>(IILHG0;DDII)V

    invoke-static {v1, p1, v2}, LT92;->a(LS92;ILd20;)V

    invoke-virtual {p2}, Landroid/view/View;->getId()I

    move-result p1

    new-instance v2, LIG0;

    iget v3, v0, LeG0;->e:I

    invoke-virtual {p2}, Landroid/view/View;->getId()I

    move-result v4

    sget-object v5, LIG0;->h:LHG0;

    iget-wide v6, v0, LeG0;->f:D

    iget v11, v0, LeG0;->k:I

    invoke-direct/range {v2 .. v11}, LIG0;-><init>(IILHG0;DDII)V

    invoke-static {v1, p1, v2}, LT92;->a(LS92;ILd20;)V

    iget-wide p1, v0, LeG0;->f:D

    invoke-virtual {v0, p1, p2}, LeG0;->d(D)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string p2, "KeyboardController::keyboardWillShow"

    invoke-static {v1, p2, p1}, LT92;->b(LS92;Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    iget-wide p1, v0, LeG0;->f:D

    invoke-virtual {v0, p1, p2}, LeG0;->d(D)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string p2, "KeyboardController::keyboardDidShow"

    invoke-static {v1, p2, p1}, LT92;->b(LS92;Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    :cond_0
    return-void

    :pswitch_0
    iget-object v0, p0, Lvb0;->b:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lwb0;

    if-eqz p2, :cond_1

    if-eqz p1, :cond_2

    :cond_1
    invoke-virtual {v1}, Lwb0;->b()V

    :cond_2
    instance-of p1, p2, Landroid/widget/EditText;

    if-eqz p1, :cond_f

    move-object p1, p2

    check-cast p1, Landroid/widget/EditText;

    iput-object p1, v1, Lwb0;->e:Ljava/lang/Object;

    iget-object v0, v1, Lwb0;->d:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, LS92;

    iget-object v0, v1, Lwb0;->i:Ljava/lang/Object;

    check-cast v0, LIu;

    invoke-virtual {p1, v0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    invoke-virtual {v1}, Lwb0;->c()V

    iget-object v0, v1, Lwb0;->j:Ljava/lang/Object;

    check-cast v0, Lk0;

    const-string v3, ". Attaching to the end..."

    const-string v4, "message"

    const-string v5, "action"

    invoke-static {v0, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v6, LYE1;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    new-instance v7, LgZ;

    invoke-direct {v7, v6, v0}, LgZ;-><init>(LYE1;Lk0;)V

    const/4 v6, 0x0

    const/4 v8, 0x0

    :try_start_0
    const-class v0, Lsz1;

    const-string v9, "mListeners"

    invoke-virtual {v0, v9}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    const-string v9, "getDeclaredField(...)"

    invoke-static {v0, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v9, 0x1

    invoke-virtual {v0, v9}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v0, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v9, v0, Ljava/util/ArrayList;

    if-eqz v9, :cond_3

    check-cast v0, Ljava/util/ArrayList;

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_2

    :catch_1
    move-exception v0

    goto :goto_3

    :catch_2
    move-exception v0

    goto :goto_4

    :cond_3
    move-object v0, v8

    :goto_0
    if-eqz v0, :cond_7

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v9

    if-eqz v9, :cond_4

    goto :goto_1

    :cond_4
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :cond_5
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_6

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    instance-of v10, v10, Landroid/text/TextWatcher;

    if-nez v10, :cond_5

    goto :goto_5

    :cond_6
    :goto_1
    invoke-virtual {v0, v6, v7}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/NoSuchFieldException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_5

    :goto_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    new-instance v9, Ljava/lang/StringBuilder;

    const-string v10, "Can not attach listener to be the first in the list: "

    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, v7}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    goto :goto_5

    :goto_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    new-instance v9, Ljava/lang/StringBuilder;

    const-string v10, "Can not attach listener because field `mListeners` not found: "

    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, v7}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    goto :goto_5

    :goto_4
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v9, "Can not attach listener because casting failed: "

    invoke-direct {v3, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_7
    :goto_5
    iput-object v7, v1, Lwb0;->g:Ljava/lang/Object;

    iget-object v0, v1, Lwb0;->k:Ljava/lang/Object;

    check-cast v0, Lub0;

    invoke-static {v0, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v3, Lb00;

    invoke-direct {v3, p1, v0}, Lb00;-><init>(Landroid/widget/EditText;Lub0;)V

    invoke-virtual {p1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    iget-object v4, v3, Lb00;->f:Ljava/lang/Object;

    check-cast v4, LQF;

    invoke-virtual {v0, v4}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    new-instance v0, LfG;

    const/4 v4, 0x4

    invoke-direct {v0, v3, v4}, LfG;-><init>(Ljava/lang/Object;I)V

    iput-object v0, v1, Lwb0;->h:Ljava/lang/Object;

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    sput-object v0, Lbz0;->j:Ljava/lang/ref/WeakReference;

    if-eqz p2, :cond_8

    invoke-virtual {p2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    goto :goto_6

    :cond_8
    move-object p1, v8

    :goto_6
    if-eqz p1, :cond_a

    instance-of v0, p1, LEG0;

    if-eqz v0, :cond_9

    check-cast p1, LEG0;

    goto :goto_7

    :cond_9
    invoke-interface {p1}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    goto :goto_6

    :cond_a
    move-object p1, v8

    :goto_7
    if-eqz p1, :cond_b

    move-object v8, p1

    goto :goto_8

    :cond_b
    if-eqz v2, :cond_c

    invoke-virtual {v2}, LS92;->getCurrentActivity()Landroid/app/Activity;

    move-result-object p1

    if-eqz p1, :cond_c

    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p1

    if-eqz p1, :cond_c

    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    if-eqz p1, :cond_c

    invoke-virtual {p1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v8

    :cond_c
    :goto_8
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    instance-of v0, v8, LEG0;

    if-eqz v0, :cond_d

    check-cast v8, LEG0;

    invoke-virtual {v8}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    :goto_9
    if-ge v6, v0, :cond_e

    invoke-virtual {v8, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    invoke-static {v3, p1}, Lgw2;->u(Landroid/view/View;Ljava/util/ArrayList;)V

    add-int/lit8 v6, v6, 0x1

    goto :goto_9

    :cond_d
    invoke-static {v8, p1}, Lgw2;->u(Landroid/view/View;Ljava/util/ArrayList;)V

    :cond_e
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    move-result v0

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v3

    const-string v4, "current"

    invoke-interface {v3, v4, v0}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string v0, "count"

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    invoke-interface {v3, v0, p1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string p1, "KeyboardController::focusDidSet"

    invoke-static {v2, p1, v3}, LT92;->b(LS92;Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    :cond_f
    if-nez p2, :cond_10

    sget-object p1, LH02;->d:Ltb0;

    invoke-virtual {v1, p1}, Lwb0;->a(Ltb0;)V

    :cond_10
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
