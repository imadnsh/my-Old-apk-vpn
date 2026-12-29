.class public final Lcom/adapty/ui/internal/utils/TwoWayBinding;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/utils/Binding;


# annotations
.annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0002\u0008\n\u0008\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\nR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000b\u0010\u000cR\u0016\u0010\u0008\u001a\u0004\u0018\u00010\tX\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0011\u0010\u000cR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0012\u0010\u000c\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/adapty/ui/internal/utils/TwoWayBinding;",
        "Lcom/adapty/ui/internal/utils/Binding;",
        "variable",
        "",
        "scope",
        "Lcom/adapty/ui/internal/utils/Scope;",
        "setter",
        "converter",
        "converterParams",
        "",
        "(Ljava/lang/String;Lcom/adapty/ui/internal/utils/Scope;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V",
        "getConverter",
        "()Ljava/lang/String;",
        "getConverterParams",
        "()Ljava/lang/Object;",
        "getScope",
        "()Lcom/adapty/ui/internal/utils/Scope;",
        "getSetter",
        "getVariable",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final converter:Ljava/lang/String;

.field private final converterParams:Ljava/lang/Object;

.field private final scope:Lcom/adapty/ui/internal/utils/Scope;

.field private final setter:Ljava/lang/String;

.field private final variable:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/adapty/ui/internal/utils/Scope;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    const-string v0, "variable"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "scope"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/adapty/ui/internal/utils/TwoWayBinding;->variable:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Lcom/adapty/ui/internal/utils/TwoWayBinding;->scope:Lcom/adapty/ui/internal/utils/Scope;

    .line 4
    iput-object p3, p0, Lcom/adapty/ui/internal/utils/TwoWayBinding;->setter:Ljava/lang/String;

    .line 5
    iput-object p4, p0, Lcom/adapty/ui/internal/utils/TwoWayBinding;->converter:Ljava/lang/String;

    .line 6
    iput-object p5, p0, Lcom/adapty/ui/internal/utils/TwoWayBinding;->converterParams:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Lcom/adapty/ui/internal/utils/Scope;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p7, p6, 0x8

    const/4 v0, 0x0

    if-eqz p7, :cond_0

    move-object p4, v0

    :cond_0
    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_1

    move-object p6, v0

    :goto_0
    move-object p5, p4

    move-object p4, p3

    move-object p3, p2

    move-object p2, p1

    move-object p1, p0

    goto :goto_1

    :cond_1
    move-object p6, p5

    goto :goto_0

    .line 7
    :goto_1
    invoke-direct/range {p1 .. p6}, Lcom/adapty/ui/internal/utils/TwoWayBinding;-><init>(Ljava/lang/String;Lcom/adapty/ui/internal/utils/Scope;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public getConverter()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/utils/TwoWayBinding;->converter:Ljava/lang/String;

    return-object v0
.end method

.method public getConverterParams()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/utils/TwoWayBinding;->converterParams:Ljava/lang/Object;

    return-object v0
.end method

.method public getScope()Lcom/adapty/ui/internal/utils/Scope;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/utils/TwoWayBinding;->scope:Lcom/adapty/ui/internal/utils/Scope;

    return-object v0
.end method

.method public final getSetter()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/utils/TwoWayBinding;->setter:Ljava/lang/String;

    return-object v0
.end method

.method public getVariable()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/utils/TwoWayBinding;->variable:Ljava/lang/String;

    return-object v0
.end method
