.class public final Lcom/adapty/internal/crossplatform/AdaptyRenewalTypeAdapter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LsC0;
.implements LMB0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LsC0;",
        "LMB0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0000\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00020\u0003B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\'\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\'\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/AdaptyRenewalTypeAdapter;",
        "LsC0;",
        "Lcom/adapty/models/AdaptyProductSubscriptionDetails$RenewalType;",
        "LMB0;",
        "<init>",
        "()V",
        "src",
        "Ljava/lang/reflect/Type;",
        "typeOfSrc",
        "LrC0;",
        "context",
        "LPB0;",
        "serialize",
        "(Lcom/adapty/models/AdaptyProductSubscriptionDetails$RenewalType;Ljava/lang/reflect/Type;LrC0;)LPB0;",
        "json",
        "typeOfT",
        "LLB0;",
        "deserialize",
        "(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/models/AdaptyProductSubscriptionDetails$RenewalType;",
        "crossplatform_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/models/AdaptyProductSubscriptionDetails$RenewalType;
    .locals 1

    const-string v0, "json"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeOfT"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "context"

    invoke-static {p3, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LPB0;->n()Ljava/lang/String;

    move-result-object p1

    .line 3
    const-string p2, "prepaid"

    invoke-static {p1, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    sget-object p1, Lcom/adapty/models/AdaptyProductSubscriptionDetails$RenewalType;->PREPAID:Lcom/adapty/models/AdaptyProductSubscriptionDetails$RenewalType;

    return-object p1

    .line 4
    :cond_0
    sget-object p1, Lcom/adapty/models/AdaptyProductSubscriptionDetails$RenewalType;->AUTORENEWABLE:Lcom/adapty/models/AdaptyProductSubscriptionDetails$RenewalType;

    return-object p1
.end method

.method public bridge synthetic deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/crossplatform/AdaptyRenewalTypeAdapter;->deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/models/AdaptyProductSubscriptionDetails$RenewalType;

    move-result-object p1

    return-object p1
.end method

.method public serialize(Lcom/adapty/models/AdaptyProductSubscriptionDetails$RenewalType;Ljava/lang/reflect/Type;LrC0;)LPB0;
    .locals 2

    const-string v0, "src"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeOfSrc"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "context"

    invoke-static {p3, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p1

    sget-object p2, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    const-string v0, "ENGLISH"

    const-string v1, "this as java.lang.String).toLowerCase(locale)"

    .line 3
    invoke-static {p2, v0, p1, p2, v1}, LxM;->i(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 4
    check-cast p3, LGU1;

    invoke-virtual {p3, p1}, LGU1;->c(Ljava/lang/Object;)LPB0;

    move-result-object p1

    const-string p2, "context.serialize(src.na\u2026owercase(Locale.ENGLISH))"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method public bridge synthetic serialize(Ljava/lang/Object;Ljava/lang/reflect/Type;LrC0;)LPB0;
    .locals 0

    .line 1
    check-cast p1, Lcom/adapty/models/AdaptyProductSubscriptionDetails$RenewalType;

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/crossplatform/AdaptyRenewalTypeAdapter;->serialize(Lcom/adapty/models/AdaptyProductSubscriptionDetails$RenewalType;Ljava/lang/reflect/Type;LrC0;)LPB0;

    move-result-object p1

    return-object p1
.end method
