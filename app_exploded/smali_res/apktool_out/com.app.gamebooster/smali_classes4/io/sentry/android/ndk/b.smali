.class public final synthetic Lio/sentry/android/ndk/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lio/sentry/android/ndk/d;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/ndk/d;Ljava/lang/String;I)V
    .locals 0

    iput p3, p0, Lio/sentry/android/ndk/b;->a:I

    iput-object p1, p0, Lio/sentry/android/ndk/b;->b:Lio/sentry/android/ndk/d;

    iput-object p2, p0, Lio/sentry/android/ndk/b;->c:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget v0, p0, Lio/sentry/android/ndk/b;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lio/sentry/android/ndk/b;->b:Lio/sentry/android/ndk/d;

    iget-object v0, v0, Lio/sentry/android/ndk/d;->b:Lio/sentry/ndk/NativeScope;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, Lio/sentry/android/ndk/b;->c:Ljava/lang/String;

    invoke-static {v0}, Lio/sentry/ndk/NativeScope;->nativeRemoveExtra(Ljava/lang/String;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lio/sentry/android/ndk/b;->b:Lio/sentry/android/ndk/d;

    iget-object v0, v0, Lio/sentry/android/ndk/d;->b:Lio/sentry/ndk/NativeScope;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, Lio/sentry/android/ndk/b;->c:Ljava/lang/String;

    invoke-static {v0}, Lio/sentry/ndk/NativeScope;->nativeRemoveTag(Ljava/lang/String;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
