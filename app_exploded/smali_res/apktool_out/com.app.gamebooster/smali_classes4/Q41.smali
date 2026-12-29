.class public final synthetic LQ41;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0

    iput p4, p0, LQ41;->a:I

    iput-object p1, p0, LQ41;->b:Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;

    iput-object p2, p0, LQ41;->c:Ljava/lang/String;

    iput-object p3, p0, LQ41;->d:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LQ41;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LQ41;->d:Ljava/lang/String;

    check-cast p1, LdT0;

    iget-object v1, p0, LQ41;->b:Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;

    iget-object v2, p0, LQ41;->c:Ljava/lang/String;

    invoke-static {v1, v2, v0, p1}, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->e(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Ljava/lang/String;Ljava/lang/String;LdT0;)I

    move-result p1

    :goto_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :pswitch_0
    iget-object v0, p0, LQ41;->d:Ljava/lang/String;

    check-cast p1, LdT0;

    iget-object v1, p0, LQ41;->b:Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;

    iget-object v2, p0, LQ41;->c:Ljava/lang/String;

    invoke-static {v1, v2, v0, p1}, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->d(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Ljava/lang/String;Ljava/lang/String;LdT0;)I

    move-result p1

    goto :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
