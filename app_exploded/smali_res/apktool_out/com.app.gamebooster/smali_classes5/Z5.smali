.class public final synthetic LZ5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/internal/crossplatform/EventCallback;


# instance fields
.field public final synthetic a:Lcom/adapty/react/AdaptyReactModule;


# direct methods
.method public synthetic constructor <init>(Lcom/adapty/react/AdaptyReactModule;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LZ5;->a:Lcom/adapty/react/AdaptyReactModule;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, LZ5;->a:Lcom/adapty/react/AdaptyReactModule;

    check-cast p2, Ljava/lang/String;

    invoke-static {v0, p1, p2}, Lcom/adapty/react/AdaptyReactModule;->c(Lcom/adapty/react/AdaptyReactModule;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
