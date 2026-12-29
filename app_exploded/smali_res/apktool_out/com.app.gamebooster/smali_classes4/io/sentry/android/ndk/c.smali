.class public final synthetic Lio/sentry/android/ndk/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lio/sentry/android/ndk/d;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/ndk/d;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0

    iput p4, p0, Lio/sentry/android/ndk/c;->a:I

    iput-object p1, p0, Lio/sentry/android/ndk/c;->b:Lio/sentry/android/ndk/d;

    iput-object p2, p0, Lio/sentry/android/ndk/c;->c:Ljava/lang/String;

    iput-object p3, p0, Lio/sentry/android/ndk/c;->d:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, Lio/sentry/android/ndk/c;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lio/sentry/android/ndk/c;->b:Lio/sentry/android/ndk/d;

    iget-object v0, v0, Lio/sentry/android/ndk/d;->b:Lio/sentry/ndk/NativeScope;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, Lio/sentry/android/ndk/c;->c:Ljava/lang/String;

    iget-object v1, p0, Lio/sentry/android/ndk/c;->d:Ljava/lang/String;

    invoke-static {v0, v1}, Lio/sentry/ndk/NativeScope;->nativeSetExtra(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lio/sentry/android/ndk/c;->b:Lio/sentry/android/ndk/d;

    iget-object v0, v0, Lio/sentry/android/ndk/d;->b:Lio/sentry/ndk/NativeScope;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, Lio/sentry/android/ndk/c;->c:Ljava/lang/String;

    iget-object v1, p0, Lio/sentry/android/ndk/c;->d:Ljava/lang/String;

    invoke-static {v0, v1}, Lio/sentry/ndk/NativeScope;->nativeSetTag(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
