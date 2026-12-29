.class public final LLG0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LLG0;

.field public static final synthetic b:[LqF0;

.field public static final c:LXq1;


# direct methods
.method static constructor <clinit>()V
    .locals 11

    new-instance v0, LGt1;

    const-string v1, "prefs"

    const-string v2, "getPrefs(Landroid/content/Context;)Landroidx/datastore/core/DataStore;"

    const-class v3, LLG0;

    invoke-direct {v0, v1, v2, v3}, LGt1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)V

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->i(LGt1;)LmF0;

    move-result-object v0

    const/4 v1, 0x1

    new-array v1, v1, [LqF0;

    const/4 v2, 0x0

    aput-object v0, v1, v2

    sput-object v1, LLG0;->b:[LqF0;

    new-instance v5, LLG0;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    sput-object v5, LLG0;->a:LLG0;

    sget-object v0, LJU;->a:LAP;

    sget-object v0, LIO;->b:LIO;

    invoke-static {}, LYI;->b()Lk32;

    move-result-object v1

    invoke-virtual {v0, v1}, Lr0;->plus(LHG;)LHG;

    move-result-object v0

    invoke-static {v0}, LZI;->b(LHG;)LuF;

    move-result-object v0

    new-instance v3, LV;

    const/4 v9, 0x0

    const/4 v10, 0x7

    const/4 v4, 0x1

    const-class v6, LLG0;

    const-string v7, "sharedPreferencesMigration"

    const-string v8, "sharedPreferencesMigration(Landroid/content/Context;)Ljava/util/List;"

    invoke-direct/range {v3 .. v10}, LV;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    const/4 v1, 0x2

    const-string v2, "RN_KEYCHAIN"

    const/4 v4, 0x0

    invoke-static {v2, v4, v3, v0, v1}, Lbv2;->H(Ljava/lang/String;LT41;Lkotlin/jvm/functions/Function1;LuF;I)LXq1;

    move-result-object v0

    sput-object v0, LLG0;->c:LXq1;

    return-void
.end method
