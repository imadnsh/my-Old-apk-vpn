.class public final Lcom/adapty/ui/internal/text/TagValueSource$Binding;
.super Lcom/adapty/ui/internal/text/TagValueSource;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/utils/Binding;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/text/TagValueSource;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Binding"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002B/\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\nR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000b\u0010\u000cR\u0016\u0010\u0008\u001a\u0004\u0018\u00010\tX\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\r\u0010\u000eR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0015\u0010\u000c\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/adapty/ui/internal/text/TagValueSource$Binding;",
        "Lcom/adapty/ui/internal/text/TagValueSource;",
        "Lcom/adapty/ui/internal/utils/Binding;",
        "variable",
        "",
        "scope",
        "Lcom/adapty/ui/internal/utils/Scope;",
        "converter",
        "converterParams",
        "",
        "(Ljava/lang/String;Lcom/adapty/ui/internal/utils/Scope;Ljava/lang/String;Ljava/lang/Object;)V",
        "getConverter",
        "()Ljava/lang/String;",
        "getConverterParams",
        "()Ljava/lang/Object;",
        "defaultConverter",
        "Lcom/adapty/ui/internal/text/ConverterSpec;",
        "getDefaultConverter",
        "()Lcom/adapty/ui/internal/text/ConverterSpec;",
        "getScope",
        "()Lcom/adapty/ui/internal/utils/Scope;",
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

.field private final defaultConverter:Lcom/adapty/ui/internal/text/ConverterSpec;

.field private final scope:Lcom/adapty/ui/internal/utils/Scope;

.field private final variable:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/adapty/ui/internal/utils/Scope;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    const-string v0, "variable"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "scope"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/adapty/ui/internal/text/TagValueSource;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 3
    iput-object p1, p0, Lcom/adapty/ui/internal/text/TagValueSource$Binding;->variable:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lcom/adapty/ui/internal/text/TagValueSource$Binding;->scope:Lcom/adapty/ui/internal/utils/Scope;

    .line 5
    iput-object p3, p0, Lcom/adapty/ui/internal/text/TagValueSource$Binding;->converter:Ljava/lang/String;

    .line 6
    iput-object p4, p0, Lcom/adapty/ui/internal/text/TagValueSource$Binding;->converterParams:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Lcom/adapty/ui/internal/utils/Scope;Ljava/lang/String;Ljava/lang/Object;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p6, p5, 0x4

    const/4 v0, 0x0

    if-eqz p6, :cond_0

    move-object p3, v0

    :cond_0
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_1

    move-object p4, v0

    .line 1
    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/adapty/ui/internal/text/TagValueSource$Binding;-><init>(Ljava/lang/String;Lcom/adapty/ui/internal/utils/Scope;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public getConverter()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/text/TagValueSource$Binding;->converter:Ljava/lang/String;

    return-object v0
.end method

.method public getConverterParams()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/text/TagValueSource$Binding;->converterParams:Ljava/lang/Object;

    return-object v0
.end method

.method public getDefaultConverter()Lcom/adapty/ui/internal/text/ConverterSpec;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/text/TagValueSource$Binding;->defaultConverter:Lcom/adapty/ui/internal/text/ConverterSpec;

    return-object v0
.end method

.method public getScope()Lcom/adapty/ui/internal/utils/Scope;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/text/TagValueSource$Binding;->scope:Lcom/adapty/ui/internal/utils/Scope;

    return-object v0
.end method

.method public getVariable()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/text/TagValueSource$Binding;->variable:Ljava/lang/String;

    return-object v0
.end method
