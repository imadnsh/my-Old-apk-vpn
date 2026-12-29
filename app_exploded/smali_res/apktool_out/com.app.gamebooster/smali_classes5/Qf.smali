.class public final LQf;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final b:I

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Landroid/view/View;I)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LQf;->a:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQf;->d:Ljava/lang/Object;

    iput-object p2, p0, LQf;->c:Ljava/lang/Object;

    iput p3, p0, LQf;->b:I

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ILandroid/os/Parcelable;I)V
    .locals 0

    .line 1
    iput p4, p0, LQf;->a:I

    iput-object p1, p0, LQf;->d:Ljava/lang/Object;

    iput p2, p0, LQf;->b:I

    iput-object p3, p0, LQf;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;II)V
    .locals 0

    .line 2
    iput p4, p0, LQf;->a:I

    iput-object p1, p0, LQf;->c:Ljava/lang/Object;

    iput-object p2, p0, LQf;->d:Ljava/lang/Object;

    iput p3, p0, LQf;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget v0, p0, LQf;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LQf;->d:Ljava/lang/Object;

    check-cast v0, Landroidx/work/impl/foreground/SystemForegroundService;

    iget-object v0, v0, Landroidx/work/impl/foreground/SystemForegroundService;->e:Landroid/app/NotificationManager;

    iget-object v1, p0, LQf;->c:Ljava/lang/Object;

    check-cast v1, Landroid/app/Notification;

    iget v2, p0, LQf;->b:I

    invoke-virtual {v0, v2, v1}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LQf;->c:Ljava/lang/Object;

    check-cast v0, LB42;

    iget-object v1, p0, LQf;->d:Ljava/lang/Object;

    check-cast v1, Landroid/content/Intent;

    iget v2, p0, LQf;->b:I

    invoke-virtual {v0, v2, v1}, LB42;->b(ILandroid/content/Intent;)V

    return-void

    :pswitch_1
    iget-object v0, p0, LQf;->d:Ljava/lang/Object;

    check-cast v0, LFI;

    iget-object v0, v0, LFI;->b:LzI;

    iget-object v1, p0, LQf;->c:Ljava/lang/Object;

    check-cast v1, Landroid/os/Bundle;

    iget v2, p0, LQf;->b:I

    invoke-virtual {v0, v2, v1}, LzI;->onNavigationEvent(ILandroid/os/Bundle;)V

    return-void

    :pswitch_2
    iget-object v0, p0, LQf;->d:Ljava/lang/Object;

    check-cast v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    iget-object v1, p0, LQf;->c:Ljava/lang/Object;

    check-cast v1, Landroid/view/View;

    iget v2, p0, LQf;->b:I

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v2, v3}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->M(Landroid/view/View;IZ)V

    return-void

    :pswitch_3
    iget-object v0, p0, LQf;->c:Ljava/lang/Object;

    check-cast v0, Landroid/widget/TextView;

    iget-object v1, p0, LQf;->d:Ljava/lang/Object;

    check-cast v1, Landroid/graphics/Typeface;

    iget v2, p0, LQf;->b:I

    invoke-virtual {v0, v1, v2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
