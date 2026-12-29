.class public final Lcom/adapty/ui/internal/text/TagValueSource$Literal;
.super Lcom/adapty/ui/internal/text/TagValueSource;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/text/TagValueSource;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Literal"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/adapty/ui/internal/text/TagValueSource$Literal;",
        "Lcom/adapty/ui/internal/text/TagValueSource;",
        "value",
        "",
        "defaultConverter",
        "Lcom/adapty/ui/internal/text/ConverterSpec;",
        "(Ljava/lang/Object;Lcom/adapty/ui/internal/text/ConverterSpec;)V",
        "getDefaultConverter",
        "()Lcom/adapty/ui/internal/text/ConverterSpec;",
        "getValue",
        "()Ljava/lang/Object;",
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
.field private final defaultConverter:Lcom/adapty/ui/internal/text/ConverterSpec;

.field private final value:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/Object;Lcom/adapty/ui/internal/text/ConverterSpec;)V
    .locals 1

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/adapty/ui/internal/text/TagValueSource;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 3
    iput-object p1, p0, Lcom/adapty/ui/internal/text/TagValueSource$Literal;->value:Ljava/lang/Object;

    .line 4
    iput-object p2, p0, Lcom/adapty/ui/internal/text/TagValueSource$Literal;->defaultConverter:Lcom/adapty/ui/internal/text/ConverterSpec;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Lcom/adapty/ui/internal/text/ConverterSpec;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    .line 1
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/adapty/ui/internal/text/TagValueSource$Literal;-><init>(Ljava/lang/Object;Lcom/adapty/ui/internal/text/ConverterSpec;)V

    return-void
.end method


# virtual methods
.method public getDefaultConverter()Lcom/adapty/ui/internal/text/ConverterSpec;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/text/TagValueSource$Literal;->defaultConverter:Lcom/adapty/ui/internal/text/ConverterSpec;

    return-object v0
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/text/TagValueSource$Literal;->value:Ljava/lang/Object;

    return-object v0
.end method
