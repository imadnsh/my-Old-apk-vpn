.class public final Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr;
.super Lcom/adapty/ui/internal/text/StringWrapper;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/text/StringWrapper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ComplexStr"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0000\u0018\u00002\u00020\u0001:\u0001\u0013B\u0017\u0008\u0000\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J1\u0010\u000e\u001a\u00020\r2\u0016\u0008\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\t\u0018\u00010\u00072\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u001d\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr;",
        "Lcom/adapty/ui/internal/text/StringWrapper;",
        "",
        "Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart;",
        "parts",
        "<init>",
        "(Ljava/util/List;)V",
        "Lkotlin/Function1;",
        "Lcom/adapty/ui/internal/store/Message;",
        "LTi2;",
        "dispatch",
        "Lcom/adapty/ui/internal/ui/NavigationEntry;",
        "screen",
        "Lcom/adapty/ui/internal/text/AnnotatedStr;",
        "resolve",
        "(Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;)Lcom/adapty/ui/internal/text/AnnotatedStr;",
        "Ljava/util/List;",
        "getParts",
        "()Ljava/util/List;",
        "ComplexStrPart",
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


# instance fields
.field private final parts:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart;",
            ">;)V"
        }
    .end annotation

    const-string v0, "parts"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lcom/adapty/ui/internal/text/StringWrapper;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object p1, p0, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr;->parts:Ljava/util/List;

    return-void
.end method

.method public static synthetic resolve$default(Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;ILjava/lang/Object;)Lcom/adapty/ui/internal/text/AnnotatedStr;
    .locals 1

    and-int/lit8 p4, p3, 0x1

    const/4 v0, 0x0

    if-eqz p4, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    move-object p2, v0

    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr;->resolve(Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;)Lcom/adapty/ui/internal/text/AnnotatedStr;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final getParts()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr;->parts:Ljava/util/List;

    return-object v0
.end method

.method public final resolve(Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;)Lcom/adapty/ui/internal/text/AnnotatedStr;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            ")",
            "Lcom/adapty/ui/internal/text/AnnotatedStr;"
        }
    .end annotation

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v1, Lud;

    invoke-direct {v1}, Lud;-><init>()V

    iget-object v2, p0, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr;->parts:Ljava/util/List;

    check-cast v2, Ljava/lang/Iterable;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart;

    instance-of v4, v3, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Text;

    if-eqz v4, :cond_1

    check-cast v3, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Text;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Text;->getStr()Lcom/adapty/ui/internal/text/StringWrapper$Single;

    move-result-object v3

    invoke-static {v1, v3, p1, p2}, Lcom/adapty/ui/internal/text/StringWrapperKt;->access$append(Lud;Lcom/adapty/ui/internal/text/StringWrapper$Single;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    goto :goto_0

    :cond_1
    instance-of v4, v3, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Image;

    if-eqz v4, :cond_0

    move-object v4, v3

    check-cast v4, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Image;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Image;->getActions()Ljava/util/List;

    move-result-object v5

    check-cast v5, Ljava/util/Collection;

    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_2

    if-eqz p1, :cond_2

    if-eqz p2, :cond_2

    invoke-virtual {v4}, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Image;->getActions()Ljava/util/List;

    move-result-object v5

    new-instance v6, LJO0;

    new-instance v7, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$resolve$annotatedString$1$1$1;

    invoke-direct {v7, p1, v5, p2}, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$resolve$annotatedString$1$1$1;-><init>(Lkotlin/jvm/functions/Function1;Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    const-string v5, "action"

    const/4 v8, 0x0

    invoke-direct {v6, v5, v8, v7}, LJO0;-><init>(Ljava/lang/String;Ll92;LMO0;)V

    invoke-virtual {v1, v6}, Lud;->d(LJO0;)I

    move-result v5

    :try_start_0
    check-cast v3, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Image;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Image;->getId()Ljava/lang/String;

    move-result-object v3

    invoke-static {v1, v3}, LU51;->l(Lud;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v1, v5}, Lud;->c(I)V

    goto :goto_1

    :catchall_0
    move-exception p1

    invoke-virtual {v1, v5}, Lud;->c(I)V

    throw p1

    :cond_2
    invoke-virtual {v4}, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Image;->getId()Ljava/lang/String;

    move-result-object v3

    invoke-static {v1, v3}, LU51;->l(Lud;Ljava/lang/String;)V

    :goto_1
    invoke-virtual {v4}, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Image;->getId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4}, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Image;->getInlineContent()Lzw0;

    move-result-object v4

    invoke-interface {v0, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_3
    invoke-virtual {v1}, Lud;->e()Lwd;

    move-result-object p1

    new-instance p2, Lcom/adapty/ui/internal/text/AnnotatedStr;

    invoke-direct {p2, p1, v0}, Lcom/adapty/ui/internal/text/AnnotatedStr;-><init>(Lwd;Ljava/util/Map;)V

    return-object p2
.end method
