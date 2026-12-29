.class public final LDI;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:Landroid/os/Parcelable;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LFI;IILandroid/os/Bundle;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LDI;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LDI;->e:Ljava/lang/Object;

    iput p2, p0, LDI;->b:I

    iput p3, p0, LDI;->c:I

    iput-object p4, p0, LDI;->d:Landroid/os/Parcelable;

    return-void
.end method

.method public constructor <init>(Landroidx/work/impl/foreground/SystemForegroundService;ILandroid/app/Notification;I)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LDI;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LDI;->e:Ljava/lang/Object;

    iput p2, p0, LDI;->b:I

    iput-object p3, p0, LDI;->d:Landroid/os/Parcelable;

    iput p4, p0, LDI;->c:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    iget v0, p0, LDI;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LDI;->d:Landroid/os/Parcelable;

    check-cast v0, Landroid/app/Notification;

    iget-object v1, p0, LDI;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/work/impl/foreground/SystemForegroundService;

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1f

    iget v4, p0, LDI;->c:I

    iget v5, p0, LDI;->b:I

    if-lt v2, v3, :cond_0

    invoke-static {v1, v5, v0, v4}, LH42;->a(Landroid/app/Service;ILandroid/app/Notification;I)V

    goto :goto_0

    :cond_0
    const/16 v3, 0x1d

    if-lt v2, v3, :cond_1

    invoke-static {v1, v5, v0, v4}, LG42;->a(Landroid/app/Service;ILandroid/app/Notification;I)V

    goto :goto_0

    :cond_1
    invoke-virtual {v1, v5, v0}, Landroid/app/Service;->startForeground(ILandroid/app/Notification;)V

    :goto_0
    return-void

    :pswitch_0
    iget-object v0, p0, LDI;->e:Ljava/lang/Object;

    check-cast v0, LFI;

    iget-object v0, v0, LFI;->b:LzI;

    iget-object v1, p0, LDI;->d:Landroid/os/Parcelable;

    check-cast v1, Landroid/os/Bundle;

    iget v2, p0, LDI;->b:I

    iget v3, p0, LDI;->c:I

    invoke-virtual {v0, v2, v3, v1}, LzI;->onActivityResized(IILandroid/os/Bundle;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
