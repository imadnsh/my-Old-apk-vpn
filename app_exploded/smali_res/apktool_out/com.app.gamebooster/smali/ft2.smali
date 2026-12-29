.class public final Lft2;
.super LyB2;
.source "SourceFile"


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Lht2;


# direct methods
.method public synthetic constructor <init>(Lht2;I)V
    .locals 0

    iput p2, p0, Lft2;->i:I

    iput-object p1, p0, Lft2;->j:Lht2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final c()V
    .locals 4

    iget v0, p0, Lft2;->i:I

    const/4 v1, 0x0

    iget-object v2, p0, Lft2;->j:Lht2;

    packed-switch v0, :pswitch_data_0

    iput-object v1, v2, Lht2;->O:LLo2;

    iget-object v0, v2, Lht2;->z:Landroidx/appcompat/widget/ActionBarContainer;

    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    return-void

    :pswitch_0
    iget-boolean v0, v2, Lht2;->K:Z

    if-eqz v0, :cond_0

    iget-object v0, v2, Lht2;->C:Landroid/view/View;

    if-eqz v0, :cond_0

    const/4 v3, 0x0

    invoke-virtual {v0, v3}, Landroid/view/View;->setTranslationY(F)V

    iget-object v0, v2, Lht2;->z:Landroidx/appcompat/widget/ActionBarContainer;

    invoke-virtual {v0, v3}, Landroid/view/View;->setTranslationY(F)V

    :cond_0
    iget-object v0, v2, Lht2;->z:Landroidx/appcompat/widget/ActionBarContainer;

    const/16 v3, 0x8

    invoke-virtual {v0, v3}, Landroidx/appcompat/widget/ActionBarContainer;->setVisibility(I)V

    iget-object v0, v2, Lht2;->z:Landroidx/appcompat/widget/ActionBarContainer;

    const/4 v3, 0x0

    invoke-virtual {v0, v3}, Landroidx/appcompat/widget/ActionBarContainer;->setTransitioning(Z)V

    iput-object v1, v2, Lht2;->O:LLo2;

    iget-object v0, v2, Lht2;->G:LbA2;

    if-eqz v0, :cond_1

    iget-object v3, v2, Lht2;->F:Lgt2;

    invoke-virtual {v0, v3}, LbA2;->P(LO3;)V

    iput-object v1, v2, Lht2;->F:Lgt2;

    iput-object v1, v2, Lht2;->G:LbA2;

    :cond_1
    iget-object v0, v2, Lht2;->y:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    if-eqz v0, :cond_2

    sget-object v1, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {v0}, Lnn2;->c(Landroid/view/View;)V

    :cond_2
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
