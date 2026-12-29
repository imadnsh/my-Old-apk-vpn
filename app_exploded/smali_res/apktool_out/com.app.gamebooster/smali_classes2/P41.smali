.class public final synthetic LP41;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0

    iput p6, p0, LP41;->a:I

    iput-object p1, p0, LP41;->b:Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;

    iput-object p2, p0, LP41;->c:Ljava/lang/String;

    iput-object p3, p0, LP41;->d:Ljava/lang/String;

    iput-object p4, p0, LP41;->e:Ljava/lang/String;

    iput-object p5, p0, LP41;->f:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, LP41;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v5, p0, LP41;->f:Ljava/lang/String;

    move-object v6, p1

    check-cast v6, LdT0;

    iget-object v1, p0, LP41;->b:Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;

    iget-object v2, p0, LP41;->c:Ljava/lang/String;

    iget-object v3, p0, LP41;->d:Ljava/lang/String;

    iget-object v4, p0, LP41;->e:Ljava/lang/String;

    invoke-static/range {v1 .. v6}, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->c(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LdT0;)I

    move-result p1

    :goto_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :pswitch_0
    iget-object v4, p0, LP41;->f:Ljava/lang/String;

    move-object v5, p1

    check-cast v5, LdT0;

    iget-object v0, p0, LP41;->b:Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;

    iget-object v1, p0, LP41;->c:Ljava/lang/String;

    iget-object v2, p0, LP41;->d:Ljava/lang/String;

    iget-object v3, p0, LP41;->e:Ljava/lang/String;

    invoke-static/range {v0 .. v5}, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->b(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LdT0;)I

    move-result p1

    goto :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
