.class public final Lsz1;
.super Lsf;
.source "SourceFile"


# static fields
.field public static final O:Landroid/text/method/QwertyKeyListener;


# instance fields
.field public A:Ljava/lang/String;

.field public B:I

.field public C:I

.field public D:Z

.field public E:Z

.field public F:Z

.field public G:Z

.field public H:Ljava/lang/String;

.field public I:LUh1;

.field public J:Lt02;

.field public K:Z

.field public L:Lcom/facebook/react/uimanager/events/EventDispatcher;

.field public M:Lpz1;

.field public N:Ljava/lang/String;

.field public final g:Landroid/view/inputmethod/InputMethodManager;

.field public final h:Ljava/lang/String;

.field public i:Z

.field public final j:I

.field public final k:I

.field public l:I

.field public m:Ljava/util/concurrent/CopyOnWriteArrayList;

.field public n:I

.field public o:Z

.field public p:Ljava/lang/String;

.field public q:Ljava/util/List;

.field public r:Z

.field public s:LIP1;

.field public t:LeF;

.field public u:LIN1;

.field public v:Loz1;

.field public w:Z

.field public x:Z

.field public final y:LU62;

.field public z:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    invoke-static {}, Landroid/text/method/QwertyKeyListener;->getInstanceForFullKeyboard()Landroid/text/method/QwertyKeyListener;

    move-result-object v0

    const-string v1, "getInstanceForFullKeyboard(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sput-object v0, Lsz1;->O:Landroid/text/method/QwertyKeyListener;

    return-void
.end method

.method public constructor <init>(LS92;)V
    .locals 3

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-direct {p0, p1, v0, v1}, Lsf;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const-class v2, Lsz1;

    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Lsz1;->h:Ljava/lang/String;

    const/4 v2, -0x1

    iput v2, p0, Lsz1;->B:I

    iput v2, p0, Lsz1;->C:I

    sget-object v2, LUh1;->b:LUh1;

    iput-object v2, p0, Lsz1;->I:LUh1;

    const-string v2, "input_method"

    invoke-virtual {p1, v2}, Lcom/facebook/react/bridge/ReactContext;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    const-string v2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"

    invoke-static {p1, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Landroid/view/inputmethod/InputMethodManager;

    iput-object p1, p0, Lsz1;->g:Landroid/view/inputmethod/InputMethodManager;

    invoke-virtual {p0}, Landroid/widget/TextView;->getGravity()I

    move-result p1

    const v2, 0x800007

    and-int/2addr p1, v2

    iput p1, p0, Lsz1;->j:I

    invoke-virtual {p0}, Landroid/widget/TextView;->getGravity()I

    move-result p1

    and-int/lit8 p1, p1, 0x70

    iput p1, p0, Lsz1;->k:I

    iput v1, p0, Lsz1;->l:I

    iput-boolean v1, p0, Lsz1;->i:Z

    iput-boolean v1, p0, Lsz1;->r:Z

    iput-object v0, p0, Lsz1;->m:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p0}, Landroid/widget/TextView;->getInputType()I

    move-result p1

    iput p1, p0, Lsz1;->n:I

    iget-object p1, p0, Lsz1;->v:Loz1;

    if-nez p1, :cond_0

    new-instance p1, Loz1;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lsz1;->v:Loz1;

    :cond_0
    iput-object v0, p0, Lsz1;->u:LIN1;

    new-instance p1, LU62;

    invoke-direct {p1}, LU62;-><init>()V

    iput-object p1, p0, Lsz1;->y:LU62;

    invoke-virtual {p0}, Lsz1;->b()V

    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1b

    if-gt p1, v1, :cond_1

    const/4 p1, 0x1

    invoke-virtual {p0, p1, v0}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->isFocusable()Z

    move-result p1

    invoke-virtual {p0}, Landroid/view/View;->getImportantForAccessibility()I

    move-result v0

    new-instance v1, Lrz1;

    invoke-direct {v1, p0, p1, v0}, Lrz1;-><init>(Lsz1;ZI)V

    invoke-static {p0, v1}, Lxn2;->q(Landroid/view/View;LC2;)V

    new-instance p1, Lqz1;

    invoke-direct {p1, p0}, Lqz1;-><init>(Lsz1;)V

    invoke-virtual {p0, p1}, Lsf;->setCustomSelectionActionModeCallback(Landroid/view/ActionMode$Callback;)V

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setCustomInsertionActionModeCallback(Landroid/view/ActionMode$Callback;)V

    return-void
.end method

.method private final getTextWatcherDelegator()Lpz1;
    .locals 1

    iget-object v0, p0, Lsz1;->M:Lpz1;

    if-nez v0, :cond_0

    new-instance v0, Lpz1;

    invoke-direct {v0, p0}, Lpz1;-><init>(Lsz1;)V

    iput-object v0, p0, Lsz1;->M:Lpz1;

    :cond_0
    iget-object v0, p0, Lsz1;->M:Lpz1;

    return-object v0
.end method


# virtual methods
.method public final addTextChangedListener(Landroid/text/TextWatcher;)V
    .locals 1

    const-string v0, "watcher"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lsz1;->m:Ljava/util/concurrent/CopyOnWriteArrayList;

    if-nez v0, :cond_0

    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Lsz1;->m:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {p0}, Lsz1;->getTextWatcherDelegator()Lpz1;

    move-result-object v0

    invoke-super {p0, v0}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    :cond_0
    iget-object v0, p0, Lsz1;->m:Ljava/util/concurrent/CopyOnWriteArrayList;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    return-void
.end method

.method public final b()V
    .locals 3

    iget-object v0, p0, Lsz1;->y:LU62;

    invoke-virtual {v0}, LU62;->a()I

    move-result v1

    int-to-float v1, v1

    const/4 v2, 0x0

    invoke-virtual {p0, v2, v1}, Landroid/widget/TextView;->setTextSize(IF)V

    invoke-virtual {v0}, LU62;->b()F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setLetterSpacing(F)V

    :cond_0
    return-void
.end method

.method public final c(I)I
    .locals 5

    invoke-virtual {p0}, Lsf;->getText()Landroid/text/Editable;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lsf;->getText()Landroid/text/Editable;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    :goto_0
    int-to-double v1, p1

    int-to-double v3, v0

    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->min(DD)D

    move-result-wide v0

    const-wide/16 v2, 0x0

    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->max(DD)D

    move-result-wide v0

    double-to-int p1, v0

    return p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Required value was null."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final d()V
    .locals 3

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-gt v0, v1, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->isInTouchMode()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type android.view.ViewGroup"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/view/ViewGroup;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getDescendantFocusability()I

    move-result v1

    const/high16 v2, 0x60000

    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->setDescendantFocusability(I)V

    invoke-virtual {p0}, Landroid/view/View;->clearFocus()V

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->setDescendantFocusability(I)V

    goto :goto_1

    :cond_1
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->clearFocus()V

    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    move-result-object v0

    const/4 v1, 0x0

    iget-object v2, p0, Lsz1;->g:Landroid/view/inputmethod/InputMethodManager;

    invoke-virtual {v2, v0, v1}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    return-void
.end method

.method public final e()Z
    .locals 2

    invoke-virtual {p0}, Landroid/widget/TextView;->getInputType()I

    move-result v0

    const/high16 v1, 0x20000

    and-int/2addr v0, v1

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final f(II)V
    .locals 1

    const/4 v0, -0x1

    if-eq p1, v0, :cond_0

    if-eq p2, v0, :cond_0

    invoke-virtual {p0, p1}, Lsz1;->c(I)I

    move-result p1

    invoke-virtual {p0, p2}, Lsz1;->c(I)I

    move-result p2

    invoke-super {p0, p1, p2}, Landroid/widget/EditText;->setSelection(II)V

    :cond_0
    return-void
.end method

.method public final finalize()V
    .locals 2

    sget-object v0, Ld92;->a:Lib;

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v0

    sget-object v1, Ld92;->b:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final g(LFC1;)V
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-virtual {v0}, Landroid/widget/TextView;->getInputType()I

    move-result v2

    and-int/lit16 v2, v2, 0x90

    if-eqz v2, :cond_0

    invoke-virtual {v0}, Lsf;->getText()Landroid/text/Editable;

    move-result-object v2

    iget-object v3, v1, LFC1;->a:Landroid/text/Spannable;

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    return-void

    :cond_0
    iget v2, v1, LFC1;->b:I

    iget-object v3, v1, LFC1;->a:Landroid/text/Spannable;

    iget v4, v0, Lsz1;->l:I

    if-lt v2, v4, :cond_1e

    new-instance v2, Landroid/text/SpannableStringBuilder;

    invoke-direct {v2, v3}, Landroid/text/SpannableStringBuilder;-><init>(Ljava/lang/CharSequence;)V

    invoke-virtual {v0}, Lsf;->getText()Landroid/text/Editable;

    move-result-object v4

    const-string v5, "Required value was null."

    if-eqz v4, :cond_1d

    invoke-virtual {v0}, Landroid/widget/TextView;->length()I

    move-result v6

    const-class v7, Ljava/lang/Object;

    const/4 v8, 0x0

    invoke-interface {v4, v8, v6, v7}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v6

    array-length v7, v6

    move v9, v8

    :goto_0
    const/4 v10, 0x1

    if-ge v9, v7, :cond_8

    aget-object v11, v6, v9

    invoke-interface {v4, v11}, Landroid/text/Spanned;->getSpanFlags(Ljava/lang/Object;)I

    move-result v12

    and-int/lit8 v13, v12, 0x21

    const/16 v14, 0x21

    if-ne v13, v14, :cond_1

    goto :goto_1

    :cond_1
    move v10, v8

    :goto_1
    instance-of v13, v11, LgC1;

    if-eqz v13, :cond_2

    invoke-interface {v4, v11}, Landroid/text/Spannable;->removeSpan(Ljava/lang/Object;)V

    :cond_2
    if-nez v10, :cond_3

    goto :goto_3

    :cond_3
    invoke-interface {v4, v11}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    move-result v10

    invoke-interface {v4, v11}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    move-result v13

    invoke-interface {v4, v11}, Landroid/text/Spannable;->removeSpan(Ljava/lang/Object;)V

    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v14

    if-gt v10, v14, :cond_7

    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v14

    if-le v13, v14, :cond_4

    goto :goto_3

    :cond_4
    move v14, v10

    :goto_2
    if-ge v14, v13, :cond_6

    invoke-interface {v4, v14}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v15

    invoke-virtual {v2, v14}, Landroid/text/SpannableStringBuilder;->charAt(I)C

    move-result v8

    if-eq v15, v8, :cond_5

    goto :goto_3

    :cond_5
    add-int/lit8 v14, v14, 0x1

    const/4 v8, 0x0

    goto :goto_2

    :cond_6
    invoke-virtual {v2, v11, v10, v13, v12}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    :cond_7
    :goto_3
    add-int/lit8 v9, v9, 0x1

    const/4 v8, 0x0

    goto :goto_0

    :cond_8
    const-class v4, Lqy1;

    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v6

    const/4 v7, 0x0

    invoke-virtual {v2, v7, v6, v4}, Landroid/text/SpannableStringBuilder;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v4

    :cond_9
    :goto_4
    invoke-virtual {v4}, Li1;->hasNext()Z

    move-result v6

    const-string v7, "span"

    iget-object v8, v0, Lsz1;->y:LU62;

    if-eqz v6, :cond_a

    invoke-virtual {v4}, Li1;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v9, v6

    check-cast v9, Lqy1;

    invoke-static {v9, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v9}, Landroid/text/style/AbsoluteSizeSpan;->getSize()I

    move-result v7

    invoke-virtual {v8}, LU62;->a()I

    move-result v8

    if-ne v7, v8, :cond_9

    invoke-virtual {v2, v6}, Landroid/text/SpannableStringBuilder;->removeSpan(Ljava/lang/Object;)V

    goto :goto_4

    :cond_a
    const-class v4, LTy1;

    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v6

    const/4 v9, 0x0

    invoke-virtual {v2, v9, v6, v4}, Landroid/text/SpannableStringBuilder;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v4

    :cond_b
    :goto_5
    invoke-virtual {v4}, Li1;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_d

    invoke-virtual {v4}, Li1;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v9, v6

    check-cast v9, LTy1;

    invoke-static {v9, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v9}, Landroid/text/style/BackgroundColorSpan;->getBackgroundColor()I

    move-result v9

    invoke-static {v0}, LGa2;->E(Landroid/view/View;)Ljava/lang/Integer;

    move-result-object v11

    if-nez v11, :cond_c

    goto :goto_5

    :cond_c
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    move-result v11

    if-ne v9, v11, :cond_b

    invoke-virtual {v2, v6}, Landroid/text/SpannableStringBuilder;->removeSpan(Ljava/lang/Object;)V

    goto :goto_5

    :cond_d
    const-class v4, Lyz1;

    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v6

    const/4 v9, 0x0

    invoke-virtual {v2, v9, v6, v4}, Landroid/text/SpannableStringBuilder;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v4

    :cond_e
    :goto_6
    invoke-virtual {v4}, Li1;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_f

    invoke-virtual {v4}, Li1;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v9, v6

    check-cast v9, Lyz1;

    invoke-static {v9, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v9}, Landroid/text/style/ForegroundColorSpan;->getForegroundColor()I

    move-result v9

    invoke-virtual {v0}, Landroid/widget/TextView;->getCurrentTextColor()I

    move-result v11

    if-ne v9, v11, :cond_e

    invoke-virtual {v2, v6}, Landroid/text/SpannableStringBuilder;->removeSpan(Ljava/lang/Object;)V

    goto :goto_6

    :cond_f
    const-class v4, LhC1;

    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v6

    const/4 v9, 0x0

    invoke-virtual {v2, v9, v6, v4}, Landroid/text/SpannableStringBuilder;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v4

    :cond_10
    :goto_7
    invoke-virtual {v4}, Li1;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_11

    invoke-virtual {v4}, Li1;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v9, v6

    check-cast v9, LhC1;

    invoke-virtual {v0}, Landroid/widget/TextView;->getPaintFlags()I

    move-result v9

    and-int/lit8 v9, v9, 0x10

    if-eqz v9, :cond_10

    invoke-virtual {v2, v6}, Landroid/text/SpannableStringBuilder;->removeSpan(Ljava/lang/Object;)V

    goto :goto_7

    :cond_11
    const-class v4, LMC1;

    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v6

    const/4 v9, 0x0

    invoke-virtual {v2, v9, v6, v4}, Landroid/text/SpannableStringBuilder;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v4

    :cond_12
    :goto_8
    invoke-virtual {v4}, Li1;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_13

    invoke-virtual {v4}, Li1;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v9, v6

    check-cast v9, LMC1;

    invoke-virtual {v0}, Landroid/widget/TextView;->getPaintFlags()I

    move-result v9

    and-int/lit8 v9, v9, 0x8

    if-eqz v9, :cond_12

    invoke-virtual {v2, v6}, Landroid/text/SpannableStringBuilder;->removeSpan(Ljava/lang/Object;)V

    goto :goto_8

    :cond_13
    const-class v4, LtI;

    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v6

    const/4 v9, 0x0

    invoke-virtual {v2, v9, v6, v4}, Landroid/text/SpannableStringBuilder;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v4

    :cond_14
    :goto_9
    invoke-virtual {v4}, Li1;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_15

    invoke-virtual {v4}, Li1;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v9, v6

    check-cast v9, LtI;

    invoke-static {v9, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v9, v9, LtI;->a:F

    invoke-virtual {v8}, LU62;->b()F

    move-result v11

    cmpg-float v9, v9, v11

    if-nez v9, :cond_14

    invoke-virtual {v2, v6}, Landroid/text/SpannableStringBuilder;->removeSpan(Ljava/lang/Object;)V

    goto :goto_9

    :cond_15
    const-class v4, LxI;

    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v6

    const/4 v9, 0x0

    invoke-virtual {v2, v9, v6, v4}, Landroid/text/SpannableStringBuilder;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v4

    :cond_16
    :goto_a
    invoke-virtual {v4}, Li1;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_19

    invoke-virtual {v4}, Li1;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v8, v6

    check-cast v8, LxI;

    invoke-static {v8, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v9, v8, LxI;->a:I

    const/4 v11, -0x1

    if-ne v9, v11, :cond_17

    const/4 v9, 0x0

    :cond_17
    iget v12, v0, Lsz1;->C:I

    if-ne v9, v12, :cond_16

    iget-object v9, v8, LxI;->d:Ljava/lang/String;

    iget-object v12, v0, Lsz1;->A:Ljava/lang/String;

    invoke-static {v9, v12}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_16

    iget v9, v8, LxI;->b:I

    if-ne v9, v11, :cond_18

    const/16 v9, 0x190

    :cond_18
    iget v11, v0, Lsz1;->B:I

    if-ne v9, v11, :cond_16

    iget-object v8, v8, LxI;->c:Ljava/lang/String;

    invoke-virtual {v0}, Landroid/widget/TextView;->getFontFeatureSettings()Ljava/lang/String;

    move-result-object v9

    invoke-static {v8, v9}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_16

    invoke-virtual {v2, v6}, Landroid/text/SpannableStringBuilder;->removeSpan(Ljava/lang/Object;)V

    goto :goto_a

    :cond_19
    iget-boolean v4, v1, LFC1;->c:Z

    iput-boolean v4, v0, Lsz1;->o:Z

    iput-boolean v10, v0, Lsz1;->K:Z

    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    move-result v3

    if-nez v3, :cond_1a

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/4 v9, 0x0

    goto :goto_b

    :cond_1a
    invoke-virtual {v0}, Lsf;->getText()Landroid/text/Editable;

    move-result-object v3

    if-eqz v3, :cond_1c

    invoke-virtual {v0}, Landroid/widget/TextView;->length()I

    move-result v4

    const/4 v9, 0x0

    invoke-interface {v3, v9, v4, v2}, Landroid/text/Editable;->replace(IILjava/lang/CharSequence;)Landroid/text/Editable;

    :goto_b
    iput-boolean v9, v0, Lsz1;->K:Z

    invoke-virtual {v0}, Landroid/widget/TextView;->getBreakStrategy()I

    move-result v2

    iget v1, v1, LFC1;->i:I

    if-eq v2, v1, :cond_1b

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setBreakStrategy(I)V

    :cond_1b
    invoke-virtual {v0}, Lsz1;->k()V

    return-void

    :cond_1c
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1d
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1e
    return-void
.end method

.method public final getContainsImages()Z
    .locals 1

    iget-boolean v0, p0, Lsz1;->o:Z

    return v0
.end method

.method public final getDisableFullscreenUI()Z
    .locals 1

    iget-boolean v0, p0, Lsz1;->r:Z

    return v0
.end method

.method public final getDisableTextDiffing$ReactAndroid_release()Z
    .locals 1

    iget-boolean v0, p0, Lsz1;->K:Z

    return v0
.end method

.method public final getDragAndDropFilter()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lsz1;->q:Ljava/util/List;

    return-object v0
.end method

.method public final getGravityHorizontal$ReactAndroid_release()I
    .locals 2

    invoke-virtual {p0}, Landroid/widget/TextView;->getGravity()I

    move-result v0

    const v1, 0x800007

    and-int/2addr v0, v1

    return v0
.end method

.method public final getGravityVertical$ReactAndroid_release()I
    .locals 1

    invoke-virtual {p0}, Landroid/widget/TextView;->getGravity()I

    move-result v0

    and-int/lit8 v0, v0, 0x70

    return v0
.end method

.method public final getNativeEventCount()I
    .locals 1

    iget v0, p0, Lsz1;->l:I

    return v0
.end method

.method public final getReturnKeyType()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lsz1;->N:Ljava/lang/String;

    return-object v0
.end method

.method public final getStagedInputType()I
    .locals 1

    iget v0, p0, Lsz1;->n:I

    return v0
.end method

.method public final getStateWrapper()Lt02;
    .locals 1

    iget-object v0, p0, Lsz1;->J:Lt02;

    return-object v0
.end method

.method public final getSubmitBehavior()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lsz1;->p:Ljava/lang/String;

    return-object v0
.end method

.method public final h()V
    .locals 6

    iget-object v0, p0, Lsz1;->t:LeF;

    if-eqz v0, :cond_2

    check-cast v0, LuC1;

    iget-object v1, v0, LuC1;->a:Lsz1;

    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    move-result v2

    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v3

    invoke-virtual {v1}, Landroid/widget/TextView;->getLayout()Landroid/text/Layout;

    move-result-object v4

    if-eqz v4, :cond_0

    invoke-virtual {v1}, Landroid/widget/TextView;->getCompoundPaddingLeft()I

    move-result v2

    invoke-virtual {v1}, Landroid/widget/TextView;->getLayout()Landroid/text/Layout;

    move-result-object v3

    invoke-virtual {v3}, Landroid/text/Layout;->getWidth()I

    move-result v3

    add-int/2addr v3, v2

    invoke-virtual {v1}, Landroid/widget/TextView;->getCompoundPaddingRight()I

    move-result v2

    add-int/2addr v2, v3

    invoke-virtual {v1}, Landroid/widget/TextView;->getCompoundPaddingTop()I

    move-result v3

    invoke-virtual {v1}, Landroid/widget/TextView;->getLayout()Landroid/text/Layout;

    move-result-object v4

    invoke-virtual {v4}, Landroid/text/Layout;->getHeight()I

    move-result v4

    add-int/2addr v4, v3

    invoke-virtual {v1}, Landroid/widget/TextView;->getCompoundPaddingBottom()I

    move-result v3

    add-int/2addr v3, v4

    :cond_0
    iget v4, v0, LuC1;->d:I

    if-ne v2, v4, :cond_1

    iget v4, v0, LuC1;->e:I

    if-eq v3, v4, :cond_2

    :cond_1
    iput v3, v0, LuC1;->e:I

    iput v2, v0, LuC1;->d:I

    iget-object v4, v0, LuC1;->b:Lcom/facebook/react/uimanager/events/EventDispatcher;

    if-eqz v4, :cond_2

    new-instance v5, Lez1;

    iget v0, v0, LuC1;->c:I

    invoke-virtual {v1}, Landroid/view/View;->getId()I

    move-result v1

    int-to-float v2, v2

    invoke-static {v2}, Lth0;->W(F)F

    move-result v2

    int-to-float v3, v3

    invoke-static {v3}, Lth0;->W(F)F

    move-result v3

    invoke-direct {v5, v2, v0, v3, v1}, Lez1;-><init>(FIFI)V

    invoke-interface {v4, v5}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_2
    invoke-static {p0}, LLV1;->C(Landroid/view/View;)Lcom/facebook/react/bridge/ReactContext;

    move-result-object v0

    iget-object v1, p0, Lsz1;->J:Lt02;

    if-nez v1, :cond_3

    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->isBridgeless()Z

    move-result v1

    if-nez v1, :cond_3

    new-instance v1, LwC1;

    invoke-direct {v1, p0}, LwC1;-><init>(Lsz1;)V

    const-class v2, Lcom/facebook/react/uimanager/UIManagerModule;

    invoke-virtual {v0, v2}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/uimanager/UIManagerModule;

    if-eqz v0, :cond_3

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v2

    invoke-virtual {v0, v2, v1}, Lcom/facebook/react/uimanager/UIManagerModule;->setViewLocalData(ILjava/lang/Object;)V

    :cond_3
    return-void
.end method

.method public final i()Z
    .locals 3

    const/16 v0, 0x82

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Landroid/view/View;->requestFocus(ILandroid/graphics/Rect;)Z

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->isInTouchMode()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {p0}, Landroid/widget/TextView;->getShowSoftInputOnFocus()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, p0, Lsz1;->g:Landroid/view/inputmethod/InputMethodManager;

    const/4 v2, 0x0

    invoke-virtual {v1, p0, v2}, Landroid/view/inputmethod/InputMethodManager;->showSoftInput(Landroid/view/View;I)Z

    :cond_0
    return v0
.end method

.method public final invalidateDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 4

    const-string v0, "drawable"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, Lsz1;->o:Z

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lsf;->getText()Landroid/text/Editable;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v1

    const-class v2, LH82;

    const/4 v3, 0x0

    invoke-interface {v0, v3, v1, v2}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LH82;

    invoke-static {v0}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-virtual {v0}, Li1;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-virtual {v0}, Li1;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LH82;

    check-cast v1, Lle0;

    iget-object v1, v1, Lle0;->l:LyJ1;

    if-ne v1, p1, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    goto :goto_0

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Required value was null."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-super {p0, p1}, Landroid/view/View;->invalidateDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public final isLayoutRequested()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final j()Z
    .locals 4

    iget-object v0, p0, Lsz1;->p:Ljava/lang/String;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_1

    invoke-virtual {p0}, Lsz1;->e()Z

    move-result v0

    if-nez v0, :cond_0

    return v2

    :cond_0
    return v1

    :cond_1
    const-string v3, "submit"

    invoke-virtual {v0, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    const-string v3, "blurAndSubmit"

    invoke-virtual {v0, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_2
    return v1

    :cond_3
    :goto_0
    return v2
.end method

.method public final k()V
    .locals 13

    iget-object v0, p0, Lsz1;->J:Lt02;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v0

    const/4 v1, -0x1

    if-ne v0, v1, :cond_1

    :goto_0
    return-void

    :cond_1
    invoke-virtual {p0}, Lsf;->getText()Landroid/text/Editable;

    move-result-object v0

    const/4 v2, 0x0

    if-eqz v0, :cond_3

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v3

    if-nez v3, :cond_2

    goto :goto_1

    :cond_2
    move v3, v2

    goto :goto_2

    :cond_3
    :goto_1
    const/4 v3, 0x1

    :goto_2
    new-instance v4, Landroid/text/SpannableStringBuilder;

    invoke-direct {v4}, Landroid/text/SpannableStringBuilder;-><init>()V

    if-eqz v0, :cond_4

    if-nez v3, :cond_4

    :try_start_0
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v5

    invoke-interface {v0, v2, v5}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v4, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :catch_0
    move-exception v0

    iget-object v5, p0, Lsz1;->h:Ljava/lang/String;

    invoke-static {v5, v0}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger;->logSoftException(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_4
    :goto_3
    if-eqz v3, :cond_6

    invoke-virtual {p0}, Landroid/widget/TextView;->getHint()Ljava/lang/CharSequence;

    move-result-object v0

    if-eqz v0, :cond_5

    invoke-virtual {p0}, Landroid/widget/TextView;->getHint()Ljava/lang/CharSequence;

    move-result-object v0

    const-string v3, "getHint(...)"

    invoke-static {v0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-lez v0, :cond_5

    invoke-virtual {p0}, Landroid/widget/TextView;->getHint()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v4, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    goto :goto_4

    :cond_5
    invoke-static {p0}, Lbp2;->b(Landroid/view/View;)I

    move-result v0

    const/4 v3, 0x2

    if-eq v0, v3, :cond_6

    const-string v0, "I"

    invoke-virtual {v4, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    :cond_6
    :goto_4
    new-instance v0, Lqy1;

    iget-object v3, p0, Lsz1;->y:LU62;

    invoke-virtual {v3}, LU62;->a()I

    move-result v5

    invoke-direct {v0, v5}, Landroid/text/style/AbsoluteSizeSpan;-><init>(I)V

    invoke-virtual {v4}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v5

    const v6, 0xff0012

    invoke-virtual {v4, v0, v2, v5, v6}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    new-instance v0, Lyz1;

    invoke-virtual {p0}, Landroid/widget/TextView;->getCurrentTextColor()I

    move-result v5

    invoke-direct {v0, v5}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    invoke-virtual {v4}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v5

    invoke-virtual {v4, v0, v2, v5, v6}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    invoke-static {p0}, LGa2;->E(Landroid/view/View;)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_7

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v5

    if-eqz v5, :cond_7

    new-instance v5, LTy1;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-direct {v5, v0}, Landroid/text/style/BackgroundColorSpan;-><init>(I)V

    invoke-virtual {v4}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v0

    invoke-virtual {v4, v5, v2, v0, v6}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    :cond_7
    invoke-virtual {p0}, Landroid/widget/TextView;->getPaintFlags()I

    move-result v0

    and-int/lit8 v0, v0, 0x10

    if-eqz v0, :cond_8

    new-instance v0, LhC1;

    invoke-direct {v0}, Landroid/text/style/StrikethroughSpan;-><init>()V

    invoke-virtual {v4}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v5

    invoke-virtual {v4, v0, v2, v5, v6}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    :cond_8
    invoke-virtual {p0}, Landroid/widget/TextView;->getPaintFlags()I

    move-result v0

    and-int/lit8 v0, v0, 0x8

    if-eqz v0, :cond_9

    new-instance v0, LMC1;

    invoke-direct {v0}, Landroid/text/style/UnderlineSpan;-><init>()V

    invoke-virtual {v4}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v5

    invoke-virtual {v4, v0, v2, v5, v6}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    :cond_9
    invoke-virtual {v3}, LU62;->b()F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v5

    if-nez v5, :cond_a

    new-instance v5, LtI;

    invoke-direct {v5, v0}, LtI;-><init>(F)V

    invoke-virtual {v4}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v0

    invoke-virtual {v4, v5, v2, v0, v6}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    :cond_a
    iget v0, p0, Lsz1;->C:I

    if-ne v0, v1, :cond_b

    iget v0, p0, Lsz1;->B:I

    if-ne v0, v1, :cond_b

    iget-object v0, p0, Lsz1;->A:Ljava/lang/String;

    if-nez v0, :cond_b

    invoke-virtual {p0}, Landroid/widget/TextView;->getFontFeatureSettings()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_c

    :cond_b
    new-instance v7, LxI;

    iget v8, p0, Lsz1;->C:I

    iget v9, p0, Lsz1;->B:I

    invoke-virtual {p0}, Landroid/widget/TextView;->getFontFeatureSettings()Ljava/lang/String;

    move-result-object v10

    iget-object v11, p0, Lsz1;->A:Ljava/lang/String;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v12

    const-string v0, "getAssets(...)"

    invoke-static {v12, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct/range {v7 .. v12}, LxI;-><init>(IILjava/lang/String;Ljava/lang/String;Landroid/content/res/AssetManager;)V

    invoke-virtual {v4}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v0

    invoke-virtual {v4, v7, v2, v0, v6}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    :cond_c
    invoke-virtual {v3}, LU62;->c()F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-nez v1, :cond_d

    new-instance v1, LuI;

    invoke-direct {v1, v0}, LuI;-><init>(F)V

    invoke-virtual {v4}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v0

    invoke-virtual {v4, v1, v2, v0, v6}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    :cond_d
    new-instance v0, LCC1;

    new-instance v1, Landroid/text/TextPaint;

    invoke-virtual {p0}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    move-result-object v3

    invoke-direct {v1, v3}, Landroid/text/TextPaint;-><init>(Landroid/graphics/Paint;)V

    invoke-direct {v0, v1}, LCC1;-><init>(Landroid/text/TextPaint;)V

    invoke-virtual {v4}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v1

    const/16 v3, 0x12

    invoke-virtual {v4, v0, v2, v1, v3}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    sget-object v0, Ld92;->a:Lib;

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    sget-object v1, Ld92;->b:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v1, v0, v4}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final l()V
    .locals 3

    iget-object v0, p0, Lsz1;->N:Ljava/lang/String;

    const/4 v1, 0x6

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v2

    sparse-switch v2, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v2, "send"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x4

    goto :goto_0

    :sswitch_1
    const-string v2, "none"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v1, 0x1

    goto :goto_0

    :sswitch_2
    const-string v2, "next"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    const/4 v1, 0x5

    goto :goto_0

    :sswitch_3
    const-string v2, "done"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :sswitch_4
    const-string v2, "go"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    const/4 v1, 0x2

    goto :goto_0

    :sswitch_5
    const-string v2, "search"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_0

    :cond_4
    const/4 v1, 0x3

    goto :goto_0

    :sswitch_6
    const-string v2, "previous"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    goto :goto_0

    :cond_5
    const/4 v1, 0x7

    :cond_6
    :goto_0
    iget-boolean v0, p0, Lsz1;->r:Z

    if-eqz v0, :cond_7

    const/high16 v0, 0x2000000

    or-int/2addr v1, v0

    :cond_7
    invoke-virtual {p0, v1}, Landroid/widget/TextView;->setImeOptions(I)V

    return-void

    :sswitch_data_0
    .sparse-switch
        -0x4bec4509 -> :sswitch_6
        -0x36059a58 -> :sswitch_5
        0xce8 -> :sswitch_4
        0x2f2382 -> :sswitch_3
        0x338af3 -> :sswitch_2
        0x33af38 -> :sswitch_1
        0x35cf88 -> :sswitch_0
    .end sparse-switch
.end method

.method public final onAttachedToWindow()V
    .locals 5

    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    invoke-virtual {p0}, Landroid/widget/TextView;->getSelectionStart()I

    move-result v0

    invoke-virtual {p0}, Landroid/widget/TextView;->getSelectionEnd()I

    move-result v1

    const/4 v2, 0x1

    invoke-virtual {p0, v2}, Landroid/widget/TextView;->setTextIsSelectable(Z)V

    invoke-virtual {p0, v0, v1}, Lsz1;->f(II)V

    iget-boolean v0, p0, Lsz1;->o:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lsf;->getText()Landroid/text/Editable;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v1

    const-class v3, LH82;

    const/4 v4, 0x0

    invoke-interface {v0, v4, v1, v3}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LH82;

    invoke-static {v0}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v0

    :goto_0
    invoke-virtual {v0}, Li1;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Li1;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LH82;

    check-cast v1, Lle0;

    iget-object v1, v1, Lle0;->k:LYe;

    iget-object v3, v1, LYe;->c:Ljava/lang/Object;

    check-cast v3, LaX;

    sget-object v4, LZW;->o:LZW;

    invoke-virtual {v3, v4}, LaX;->a(LZW;)V

    iput-boolean v2, v1, LYe;->e:Z

    invoke-virtual {v1}, LYe;->d()V

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Required value was null."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    iget-boolean v0, p0, Lsz1;->D:Z

    if-eqz v0, :cond_2

    iget-boolean v0, p0, Lsz1;->F:Z

    if-nez v0, :cond_2

    invoke-virtual {p0}, Lsz1;->i()Z

    :cond_2
    iput-boolean v2, p0, Lsz1;->F:Z

    return-void
.end method

.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 1

    const-string v0, "newConfig"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1}, Landroid/view/View;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    invoke-static {}, LZI;->r()Z

    move-result p1

    if-eqz p1, :cond_0

    sget-object p1, LZI;->f:LIA1;

    check-cast p1, LJA1;

    invoke-virtual {p1}, LJA1;->enableFontScaleChangesUpdatingLayout()Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Lsz1;->b()V

    :cond_0
    return-void
.end method

.method public final onCreateInputConnection(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;
    .locals 4

    const-string v0, "outAttrs"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, LLV1;->C(Landroid/view/View;)Lcom/facebook/react/bridge/ReactContext;

    move-result-object v0

    invoke-super {p0, p1}, Lsf;->onCreateInputConnection(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;

    move-result-object v1

    if-eqz v1, :cond_1

    iget-boolean v2, p0, Lsz1;->x:Z

    if-eqz v2, :cond_1

    new-instance v2, Ltz1;

    iget-object v3, p0, Lsz1;->L:Lcom/facebook/react/uimanager/events/EventDispatcher;

    if-eqz v3, :cond_0

    check-cast v1, LVZ;

    invoke-direct {v2, v1, v0, p0, v3}, Ltz1;-><init>(LVZ;Lcom/facebook/react/bridge/ReactContext;Lsz1;Lcom/facebook/react/uimanager/events/EventDispatcher;)V

    move-object v1, v2

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Required value was null."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    invoke-virtual {p0}, Lsz1;->e()Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object v0, p0, Lsz1;->p:Ljava/lang/String;

    if-nez v0, :cond_3

    invoke-virtual {p0}, Lsz1;->e()Z

    move-result v0

    if-nez v0, :cond_2

    const/4 v0, 0x1

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    goto :goto_1

    :cond_3
    const-string v2, "blurAndSubmit"

    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    :goto_1
    if-nez v0, :cond_4

    invoke-virtual {p0}, Lsz1;->j()Z

    move-result v0

    if-eqz v0, :cond_5

    :cond_4
    iget v0, p1, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    const v2, -0x40000001    # -1.9999999f

    and-int/2addr v0, v2

    iput v0, p1, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    :cond_5
    return-object v1
.end method

.method public final onDetachedFromWindow()V
    .locals 5

    invoke-super {p0}, Lsf;->onDetachedFromWindow()V

    iget-boolean v0, p0, Lsz1;->o:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lsf;->getText()Landroid/text/Editable;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v1

    const-class v2, LH82;

    const/4 v3, 0x0

    invoke-interface {v0, v3, v1, v2}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LH82;

    invoke-static {v0}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v0

    :goto_0
    invoke-virtual {v0}, Li1;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Li1;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LH82;

    check-cast v1, Lle0;

    iget-object v1, v1, Lle0;->k:LYe;

    iget-object v2, v1, LYe;->c:Ljava/lang/Object;

    check-cast v2, LaX;

    sget-object v4, LZW;->p:LZW;

    invoke-virtual {v2, v4}, LaX;->a(LZW;)V

    iput-boolean v3, v1, LYe;->e:Z

    invoke-virtual {v1}, LYe;->d()V

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Required value was null."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    return-void
.end method

.method public final onDragEvent(Landroid/view/DragEvent;)Z
    .locals 3

    const-string v0, "event"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lsz1;->q:Ljava/util/List;

    if-eqz v0, :cond_3

    invoke-virtual {p1}, Landroid/view/DragEvent;->getAction()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_3

    check-cast v0, Ljava/lang/Iterable;

    instance-of v1, v0, Ljava/util/Collection;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {p1}, Landroid/view/DragEvent;->getClipDescription()Landroid/content/ClipDescription;

    move-result-object v2

    invoke-virtual {v2, v1}, Landroid/content/ClipDescription;->hasMimeType(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_2
    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_3
    :goto_1
    invoke-super {p0, p1}, Lsf;->onDragEvent(Landroid/view/DragEvent;)Z

    move-result p1

    return p1
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 2

    const-string v0, "canvas"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lsz1;->I:LUh1;

    sget-object v1, LUh1;->b:LUh1;

    if-eq v0, v1, :cond_0

    invoke-static {p0, p1}, LGa2;->p(Landroid/view/View;Landroid/graphics/Canvas;)V

    :cond_0
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    return-void
.end method

.method public final onFinishTemporaryDetach()V
    .locals 4

    invoke-super {p0}, Landroid/view/View;->onFinishTemporaryDetach()V

    iget-boolean v0, p0, Lsz1;->o:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lsf;->getText()Landroid/text/Editable;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v1

    const-class v2, LH82;

    const/4 v3, 0x0

    invoke-interface {v0, v3, v1, v2}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LH82;

    invoke-static {v0}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v0

    :goto_0
    invoke-virtual {v0}, Li1;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Li1;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LH82;

    check-cast v1, Lle0;

    iget-object v1, v1, Lle0;->k:LYe;

    iget-object v2, v1, LYe;->c:Ljava/lang/Object;

    check-cast v2, LaX;

    sget-object v3, LZW;->o:LZW;

    invoke-virtual {v2, v3}, LaX;->a(LZW;)V

    const/4 v2, 0x1

    iput-boolean v2, v1, LYe;->e:Z

    invoke-virtual {v1}, LYe;->d()V

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Required value was null."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    return-void
.end method

.method public final onFocusChanged(ZILandroid/graphics/Rect;)V
    .locals 0

    invoke-super {p0, p1, p2, p3}, Landroid/view/View;->onFocusChanged(ZILandroid/graphics/Rect;)V

    if-eqz p1, :cond_0

    iget-object p1, p0, Lsz1;->s:LIP1;

    if-eqz p1, :cond_0

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Landroid/widget/TextView;->getSelectionStart()I

    move-result p2

    invoke-virtual {p0}, Landroid/widget/TextView;->getSelectionEnd()I

    move-result p3

    check-cast p1, LuC1;

    invoke-virtual {p1, p2, p3}, LuC1;->a(II)V

    :cond_0
    return-void
.end method

.method public final onKeyUp(ILandroid/view/KeyEvent;)Z
    .locals 1

    const-string v0, "event"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v0, 0x42

    if-ne p1, v0, :cond_0

    invoke-virtual {p0}, Lsz1;->e()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    move-result-object p1

    const/4 p2, 0x0

    iget-object v0, p0, Lsz1;->g:Landroid/view/inputmethod/InputMethodManager;

    invoke-virtual {v0, p1, p2}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    const/4 p1, 0x1

    return p1

    :cond_0
    invoke-super {p0, p1, p2}, Landroid/view/View;->onKeyUp(ILandroid/view/KeyEvent;)Z

    move-result p1

    return p1
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    invoke-virtual {p0}, Lsz1;->h()V

    iget-boolean p1, p0, Lsz1;->G:Z

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->isFocused()Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Landroid/widget/EditText;->selectAll()V

    const/4 p1, 0x0

    iput-boolean p1, p0, Lsz1;->G:Z

    :cond_0
    return-void
.end method

.method public final onScrollChanged(IIII)V
    .locals 17

    move/from16 v0, p1

    move/from16 v1, p2

    invoke-super/range {p0 .. p4}, Landroid/view/View;->onScrollChanged(IIII)V

    move-object/from16 v2, p0

    iget-object v3, v2, Lsz1;->u:LIN1;

    if-eqz v3, :cond_2

    check-cast v3, LuC1;

    iget-object v4, v3, LuC1;->a:Lsz1;

    iget v5, v3, LuC1;->d:I

    if-ne v5, v0, :cond_0

    iget v5, v3, LuC1;->e:I

    if-eq v5, v1, :cond_2

    :cond_0
    sget-object v5, LsN1;->k:Luq1;

    iget v6, v3, LuC1;->c:I

    invoke-virtual {v4}, Landroid/view/View;->getId()I

    move-result v7

    sget-object v8, LvN1;->d:LvN1;

    int-to-float v9, v0

    int-to-float v10, v1

    invoke-virtual {v4}, Landroid/view/View;->getWidth()I

    move-result v15

    invoke-virtual {v4}, Landroid/view/View;->getHeight()I

    move-result v16

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    invoke-static/range {v6 .. v16}, LYI;->B(IILvN1;FFFFIIII)LsN1;

    move-result-object v4

    iget-object v5, v3, LuC1;->b:Lcom/facebook/react/uimanager/events/EventDispatcher;

    if-eqz v5, :cond_1

    invoke-interface {v5, v4}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_1
    iput v0, v3, LuC1;->d:I

    iput v1, v3, LuC1;->e:I

    :cond_2
    return-void
.end method

.method public final onSelectionChanged(II)V
    .locals 1

    invoke-super {p0, p1, p2}, Landroid/widget/TextView;->onSelectionChanged(II)V

    iget-object v0, p0, Lsz1;->s:LIP1;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->hasFocus()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lsz1;->s:LIP1;

    if-eqz v0, :cond_0

    check-cast v0, LuC1;

    invoke-virtual {v0, p1, p2}, LuC1;->a(II)V

    :cond_0
    return-void
.end method

.method public final onStartTemporaryDetach()V
    .locals 5

    invoke-super {p0}, Landroid/view/View;->onStartTemporaryDetach()V

    iget-boolean v0, p0, Lsz1;->o:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lsf;->getText()Landroid/text/Editable;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v1

    const-class v2, LH82;

    const/4 v3, 0x0

    invoke-interface {v0, v3, v1, v2}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LH82;

    invoke-static {v0}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v0

    :goto_0
    invoke-virtual {v0}, Li1;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Li1;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LH82;

    check-cast v1, Lle0;

    iget-object v1, v1, Lle0;->k:LYe;

    iget-object v2, v1, LYe;->c:Ljava/lang/Object;

    check-cast v2, LaX;

    sget-object v4, LZW;->p:LZW;

    invoke-virtual {v2, v4}, LaX;->a(LZW;)V

    iput-boolean v3, v1, LYe;->e:Z

    invoke-virtual {v1}, LYe;->d()V

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Required value was null."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    return-void
.end method

.method public final onTextContextMenuItem(I)Z
    .locals 1

    const v0, 0x1020022

    if-ne p1, v0, :cond_0

    const p1, 0x1020031

    :cond_0
    invoke-super {p0, p1}, Lsf;->onTextContextMenuItem(I)Z

    move-result p1

    return p1
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 4

    const-string v0, "ev"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_2

    const/4 v2, 0x2

    if-eq v0, v2, :cond_0

    goto :goto_0

    :cond_0
    iget-boolean v0, p0, Lsz1;->w:Z

    if-eqz v0, :cond_3

    const/4 v0, -0x1

    invoke-virtual {p0, v0}, Landroid/view/View;->canScrollVertically(I)Z

    move-result v2

    const/4 v3, 0x0

    if-nez v2, :cond_1

    invoke-virtual {p0, v1}, Landroid/view/View;->canScrollVertically(I)Z

    move-result v2

    if-nez v2, :cond_1

    invoke-virtual {p0, v0}, Landroid/view/View;->canScrollHorizontally(I)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0, v1}, Landroid/view/View;->canScrollHorizontally(I)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    invoke-interface {v0, v3}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    :cond_1
    iput-boolean v3, p0, Lsz1;->w:Z

    goto :goto_0

    :cond_2
    iput-boolean v1, p0, Lsz1;->w:Z

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    invoke-interface {v0, v1}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    :cond_3
    :goto_0
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public final removeTextChangedListener(Landroid/text/TextWatcher;)V
    .locals 1

    const-string v0, "watcher"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lsz1;->m:Ljava/util/concurrent/CopyOnWriteArrayList;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    iput-object p1, p0, Lsz1;->m:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {p0}, Lsz1;->getTextWatcherDelegator()Lpz1;

    move-result-object p1

    invoke-super {p0, p1}, Landroid/widget/TextView;->removeTextChangedListener(Landroid/text/TextWatcher;)V

    :cond_0
    return-void
.end method

.method public final setAllowFontScaling(Z)V
    .locals 2

    iget-object v0, p0, Lsz1;->y:LU62;

    iget-boolean v1, v0, LU62;->a:Z

    if-eq v1, p1, :cond_0

    iput-boolean p1, v0, LU62;->a:Z

    invoke-virtual {p0}, Lsz1;->b()V

    :cond_0
    return-void
.end method

.method public final setAutoFocus(Z)V
    .locals 0

    iput-boolean p1, p0, Lsz1;->D:Z

    return-void
.end method

.method public setBackgroundColor(I)V
    .locals 0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {p0, p1}, LGa2;->h0(Landroid/view/View;Ljava/lang/Integer;)V

    return-void
.end method

.method public final setBorderRadius(F)V
    .locals 2

    sget-object v0, LDp;->a:LDp;

    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    new-instance v0, LhN0;

    invoke-static {p1}, Lth0;->W(F)F

    move-result p1

    sget-object v1, LiN0;->a:LiN0;

    invoke-direct {v0, p1, v1}, LhN0;-><init>(FLiN0;)V

    move-object p1, v0

    :goto_0
    sget-object v0, LDp;->g:Lv10;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lv10;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LDp;

    invoke-static {p0, v0, p1}, LGa2;->k0(Landroid/view/View;LDp;LhN0;)V

    return-void
.end method

.method public final setBorderStyle(Ljava/lang/String;)V
    .locals 1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    sget-object v0, LGp;->a:LW81;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, LW81;->l(Ljava/lang/String;)LGp;

    move-result-object p1

    :goto_0
    invoke-static {p0, p1}, LGa2;->l0(Landroid/view/View;LGp;)V

    return-void
.end method

.method public final setContainsImages(Z)V
    .locals 0

    iput-boolean p1, p0, Lsz1;->o:Z

    return-void
.end method

.method public final setContentSizeWatcher(LeF;)V
    .locals 0

    iput-object p1, p0, Lsz1;->t:LeF;

    return-void
.end method

.method public final setContextMenuHidden(Z)V
    .locals 0

    iput-boolean p1, p0, Lsz1;->E:Z

    return-void
.end method

.method public final setDisableFullscreenUI(Z)V
    .locals 0

    iput-boolean p1, p0, Lsz1;->r:Z

    invoke-virtual {p0}, Lsz1;->l()V

    return-void
.end method

.method public final setDisableTextDiffing$ReactAndroid_release(Z)V
    .locals 0

    iput-boolean p1, p0, Lsz1;->K:Z

    return-void
.end method

.method public final setDragAndDropFilter(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lsz1;->q:Ljava/util/List;

    return-void
.end method

.method public final setEventDispatcher(Lcom/facebook/react/uimanager/events/EventDispatcher;)V
    .locals 0

    iput-object p1, p0, Lsz1;->L:Lcom/facebook/react/uimanager/events/EventDispatcher;

    return-void
.end method

.method public final setFontFamily(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lsz1;->A:Ljava/lang/String;

    const/4 p1, 0x1

    iput-boolean p1, p0, Lsz1;->z:Z

    return-void
.end method

.method public setFontFeatureSettings(Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Landroid/widget/TextView;->getFontFeatureSettings()Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, Landroid/widget/TextView;->setFontFeatureSettings(Ljava/lang/String;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lsz1;->z:Z

    :cond_0
    return-void
.end method

.method public final setFontSize(F)V
    .locals 1

    iget-object v0, p0, Lsz1;->y:LU62;

    iput p1, v0, LU62;->b:F

    invoke-virtual {p0}, Lsz1;->b()V

    return-void
.end method

.method public final setFontStyle(Ljava/lang/String;)V
    .locals 1

    invoke-static {p1}, LFB1;->p0(Ljava/lang/String;)I

    move-result p1

    iget v0, p0, Lsz1;->C:I

    if-eq p1, v0, :cond_0

    iput p1, p0, Lsz1;->C:I

    const/4 p1, 0x1

    iput-boolean p1, p0, Lsz1;->z:Z

    :cond_0
    return-void
.end method

.method public final setFontWeight(Ljava/lang/String;)V
    .locals 1

    invoke-static {p1}, LFB1;->r0(Ljava/lang/String;)I

    move-result p1

    iget v0, p0, Lsz1;->B:I

    if-eq p1, v0, :cond_0

    iput p1, p0, Lsz1;->B:I

    const/4 p1, 0x1

    iput-boolean p1, p0, Lsz1;->z:Z

    :cond_0
    return-void
.end method

.method public final setGravityHorizontal$ReactAndroid_release(I)V
    .locals 2

    if-nez p1, :cond_0

    iget p1, p0, Lsz1;->j:I

    :cond_0
    invoke-virtual {p0}, Landroid/widget/TextView;->getGravity()I

    move-result v0

    const v1, -0x800008

    and-int/2addr v0, v1

    or-int/2addr p1, v0

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setGravity(I)V

    return-void
.end method

.method public final setGravityVertical$ReactAndroid_release(I)V
    .locals 1

    if-nez p1, :cond_0

    iget p1, p0, Lsz1;->k:I

    :cond_0
    invoke-virtual {p0}, Landroid/widget/TextView;->getGravity()I

    move-result v0

    and-int/lit8 v0, v0, -0x71

    or-int/2addr p1, v0

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setGravity(I)V

    return-void
.end method

.method public setInputType(I)V
    .locals 1

    invoke-virtual {p0}, Landroid/widget/TextView;->getTypeface()Landroid/graphics/Typeface;

    move-result-object v0

    invoke-super {p0, p1}, Landroid/widget/TextView;->setInputType(I)V

    iput p1, p0, Lsz1;->n:I

    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    invoke-virtual {p0}, Lsz1;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setSingleLine(Z)V

    :cond_0
    iget-object v0, p0, Lsz1;->v:Loz1;

    if-nez v0, :cond_1

    new-instance v0, Loz1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lsz1;->v:Loz1;

    :cond_1
    iget-object v0, p0, Lsz1;->v:Loz1;

    if-eqz v0, :cond_2

    iput p1, v0, Loz1;->a:I

    :cond_2
    invoke-super {p0, v0}, Lsf;->setKeyListener(Landroid/text/method/KeyListener;)V

    return-void
.end method

.method public final setLetterSpacingPt(F)V
    .locals 1

    iget-object v0, p0, Lsz1;->y:LU62;

    iput p1, v0, LU62;->d:F

    invoke-virtual {p0}, Lsz1;->b()V

    return-void
.end method

.method public setLineHeight(I)V
    .locals 1

    iget-object v0, p0, Lsz1;->y:LU62;

    int-to-float p1, p1

    iput p1, v0, LU62;->c:F

    return-void
.end method

.method public final setMaxFontSizeMultiplier(F)V
    .locals 2

    iget-object v0, p0, Lsz1;->y:LU62;

    iget v1, v0, LU62;->g:F

    cmpg-float v1, p1, v1

    if-nez v1, :cond_0

    return-void

    :cond_0
    invoke-virtual {v0, p1}, LU62;->e(F)V

    invoke-virtual {p0}, Lsz1;->b()V

    return-void
.end method

.method public final setNativeEventCount(I)V
    .locals 0

    iput p1, p0, Lsz1;->l:I

    return-void
.end method

.method public final setOnKeyPress(Z)V
    .locals 0

    iput-boolean p1, p0, Lsz1;->x:Z

    return-void
.end method

.method public final setOverflow(Ljava/lang/String;)V
    .locals 1

    if-nez p1, :cond_0

    sget-object p1, LUh1;->b:LUh1;

    iput-object p1, p0, Lsz1;->I:LUh1;

    goto :goto_0

    :cond_0
    sget-object v0, LUh1;->a:LTh1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, LTh1;->d(Ljava/lang/String;)LUh1;

    move-result-object p1

    if-nez p1, :cond_1

    sget-object p1, LUh1;->b:LUh1;

    :cond_1
    iput-object p1, p0, Lsz1;->I:LUh1;

    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public final setPlaceholder(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lsz1;->H:Ljava/lang/String;

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iput-object p1, p0, Lsz1;->H:Ljava/lang/String;

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    :cond_0
    return-void
.end method

.method public final setReturnKeyType(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lsz1;->N:Ljava/lang/String;

    invoke-virtual {p0}, Lsz1;->l()V

    return-void
.end method

.method public final setScrollWatcher(LIN1;)V
    .locals 0

    iput-object p1, p0, Lsz1;->u:LIN1;

    return-void
.end method

.method public final setSelectTextOnFocus(Z)V
    .locals 0

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setSelectAllOnFocus(Z)V

    iput-boolean p1, p0, Lsz1;->G:Z

    return-void
.end method

.method public final setSelectionWatcher$ReactAndroid_release(LIP1;)V
    .locals 0

    iput-object p1, p0, Lsz1;->s:LIP1;

    return-void
.end method

.method public final setSettingTextFromJS(Z)V
    .locals 0

    iput-boolean p1, p0, Lsz1;->i:Z

    return-void
.end method

.method public final setSettingTextFromState(Z)V
    .locals 0

    return-void
.end method

.method public final setStagedInputType(I)V
    .locals 0

    iput p1, p0, Lsz1;->n:I

    return-void
.end method

.method public final setStateWrapper(Lt02;)V
    .locals 0

    iput-object p1, p0, Lsz1;->J:Lt02;

    return-void
.end method

.method public final setSubmitBehavior(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lsz1;->p:Ljava/lang/String;

    return-void
.end method

.method public final verifyDrawable(Landroid/graphics/drawable/Drawable;)Z
    .locals 4

    const-string v0, "drawable"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, Lsz1;->o:Z

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lsf;->getText()Landroid/text/Editable;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v1

    const-class v2, LH82;

    const/4 v3, 0x0

    invoke-interface {v0, v3, v1, v2}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LH82;

    invoke-static {v0}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v0

    :cond_0
    invoke-virtual {v0}, Li1;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-virtual {v0}, Li1;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LH82;

    check-cast v1, Lle0;

    iget-object v1, v1, Lle0;->l:LyJ1;

    if-ne v1, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Required value was null."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-super {p0, p1}, Landroid/view/View;->verifyDrawable(Landroid/graphics/drawable/Drawable;)Z

    move-result p1

    return p1
.end method
