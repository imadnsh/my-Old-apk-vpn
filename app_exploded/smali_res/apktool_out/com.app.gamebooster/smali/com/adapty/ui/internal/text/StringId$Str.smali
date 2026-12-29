.class public final Lcom/adapty/ui/internal/text/StringId$Str;
.super Lcom/adapty/ui/internal/text/StringId;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/text/StringId;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Str"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u00002\u00020\u0001B%\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0008R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\nR\"\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/adapty/ui/internal/text/StringId$Str;",
        "Lcom/adapty/ui/internal/text/StringId;",
        "source",
        "Lcom/adapty/ui/internal/utils/StringSource;",
        "tagValues",
        "",
        "",
        "Lcom/adapty/ui/internal/text/TagValueSource;",
        "(Lcom/adapty/ui/internal/utils/StringSource;Ljava/util/Map;)V",
        "getSource$adapty_ui_release",
        "()Lcom/adapty/ui/internal/utils/StringSource;",
        "getTagValues$adapty_ui_release",
        "()Ljava/util/Map;",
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
.field private final source:Lcom/adapty/ui/internal/utils/StringSource;

.field private final tagValues:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/internal/text/TagValueSource;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/utils/StringSource;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/utils/StringSource;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/adapty/ui/internal/text/TagValueSource;",
            ">;)V"
        }
    .end annotation

    const-string v0, "source"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lcom/adapty/ui/internal/text/StringId;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object p1, p0, Lcom/adapty/ui/internal/text/StringId$Str;->source:Lcom/adapty/ui/internal/utils/StringSource;

    iput-object p2, p0, Lcom/adapty/ui/internal/text/StringId$Str;->tagValues:Ljava/util/Map;

    return-void
.end method


# virtual methods
.method public final getSource$adapty_ui_release()Lcom/adapty/ui/internal/utils/StringSource;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/text/StringId$Str;->source:Lcom/adapty/ui/internal/utils/StringSource;

    return-object v0
.end method

.method public final getTagValues$adapty_ui_release()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/internal/text/TagValueSource;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/text/StringId$Str;->tagValues:Ljava/util/Map;

    return-object v0
.end method
