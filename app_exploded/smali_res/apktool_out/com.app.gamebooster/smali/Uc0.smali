.class public final LUc0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroidx/fragment/app/o;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/o;I)V
    .locals 0

    iput p2, p0, LUc0;->a:I

    iput-object p1, p0, LUc0;->b:Landroidx/fragment/app/o;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, LUc0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LUc0;->b:Landroidx/fragment/app/o;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroidx/fragment/app/o;->callStartTransitionListener(Z)V

    return-void

    :pswitch_0
    iget-object v0, p0, LUc0;->b:Landroidx/fragment/app/o;

    invoke-virtual {v0}, Landroidx/fragment/app/o;->startPostponedEnterTransition()V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
